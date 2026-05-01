package controller;

import java.io.File;
import java.awt.image.BufferedImage;

import javafx.scene.image.Image;
import service.PathfindingService;
import service.SimilarityService;
import ui.ImagePanel;
import ui.MainWindow;

import data_structures.CustomList;
import graph.Graph;
import graph.Node;
import image.ImageGraphBuilder;
import image.ImageLoader;

public class AppController{
	
	private MainWindow mainWindow;
	private File loadedImage;
	private ImagePanel imagePanel;
	
	private boolean showGraph = false;
	private boolean showHeatmap = false;
	private boolean showPath = false;
	private Image image;
	
    private Graph<Node> graph;
    private final PathfindingService<Node> pathService;
    private final SimilarityService<Node> similarityService;
    private final ImageLoader imageLoader;
    private final ImageGraphBuilder imageGraphBuilder;
	
	//Modes
	private enum Mode{
		NONE,
		START,
		END
	}
	
	private Mode currentMode = Mode.NONE;
	
	private double startX, startY;
	private double endX, endY;
	
	public AppController() {
		
        this.pathService = new PathfindingService<>();
        this.similarityService = new SimilarityService<>();
        this.imageLoader = new ImageLoader();
        this.imageGraphBuilder = new ImageGraphBuilder();
        this.graph = new Graph<>();
		
	}
	
	//called once after UI is created
	public void setMainWindow(MainWindow mainWindow) {
		this.mainWindow = mainWindow;
	}
	
	public void setImagePanel(ImagePanel imagePanel) {
	    this.imagePanel = imagePanel;
	}
	
	private void updateStatus(String message) {
		if(mainWindow != null) {
			mainWindow.updateStatus(message);
		}
		System.out.println(message);
	}

	public void handleCanvasClik(double x, double y) {
		// TODO Auto-generated method stub
		switch(currentMode) {
		
		case START:
			startX = x;
			startY = y;
			updateStatus("Start point set at (" + x + ", " + y + ")");
			
			if(imagePanel != null) {
				imagePanel.drawStartPoint(x, y);
			}
			
            currentMode = Mode.NONE;
            break;
            
		case END:
			endX = x;
			endY = y;
			updateStatus("End point set at (" + x + ", " + y + ")");
			
            if (imagePanel != null) {
                imagePanel.drawEndPoint(x, y);
            }
			
            currentMode = Mode.NONE;
            break;
            
		default:
			System.out.println("Canvas clicked at: (" + x + ", " + y + ")");
			
		}		
	}

	public void uploadImage(File file) {
		// TODO Auto-generated method stub
		if(file == null) {
			updateStatus("No Image selected");
			return;
		}
		
	    try {
	        loadedImage = file;
	        graph = null;
	        showGraph = false;

	        image = new Image(file.toURI().toString(), false);

	        updateStatus("Image loaded: " + file.getName());

	        if (imagePanel != null) {
	            imagePanel.setImage(image);
	        }

	    } catch (Exception e) {
	        updateStatus("Failed to load image");
	        e.printStackTrace();
	    }
		
	}
	
	//overload
	public void uploadImage() {
		updateStatus("Upload triggered (waiting for file chooser)");
	}

	public void generateGraph() {
		if (loadedImage == null) {
			updateStatus("Please upload an image before generating a graph");
			return;
		}

		try {
			BufferedImage bufferedImage = imageLoader.loadImage(loadedImage.getAbsolutePath());
			graph = imageGraphBuilder.buildGraph(bufferedImage);
			updateStatus("Graph generated successfully from image");

			if (showGraph && imagePanel != null) {
				redraw();
			}
		} catch (Exception e) {
			updateStatus("Failed to generate graph: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public void enableStartSelection() {
		// TODO Auto-generated method stub
		currentMode = Mode.START;
		 System.out.println("Select Start mode enabled");
	}

	public void enableEndSelection() {
		// TODO Auto-generated method stub
		currentMode = Mode.END;
		 System.out.println("Select End mode enabled");
	}

    //updated runPathfinding
    public CustomList<Node> runPathfinding(char type, Node start, Node end) {
        return pathService.find(type, graph, start, end);
    }

 
    public double runSimilarity(Graph<Node> g1, Graph<Node> g2) {
        return similarityService.compare(g1, g2);
    }
    
	
	public void reset() {
		// TODO Auto-generated method stub
		currentMode = Mode.NONE;
		
		startY = 0;
		startX = 0;
		endX = 0;
		endY = 0;
		
	    showGraph = false;
	    showHeatmap = false;
	    showPath = false;
		
		System.out.println("System reset (state cleared)");
		
		if(imagePanel != null) {
			imagePanel.clearCanvas();
		}
	}
	
	public void viewGraph() {
		if (loadedImage == null) {
			updateStatus("Please upload an image first");
			return;
		}

		if (graph == null) {
			generateGraph();
			if (graph == null) {
				return;
			}
		}

		showGraph = true;
		updateStatus("Graph View ON");
		redraw();
	}

	public void toggleGraph() {
		viewGraph();
	}
	
	public void toggleHeatmap() {
		showHeatmap = !showHeatmap;
		updateStatus("Heatmap Layer: " + (showHeatmap ? "ON" : "OFF"));
		redraw();
	}
	
	public void togglePath() {
		showPath = !showPath;
		updateStatus("Path Layer: " + (showPath? "ON" : "OFF"));
		redraw();
	}

	private void redraw() {
		// TODO Auto-generated method stub
		if(imagePanel == null) {
			return;
		}
		
		imagePanel.clearCanvas();
		
		if(showGraph) {
			if (graph != null) {
				imagePanel.drawGraph(graph);
			} else {
				imagePanel.drawGraphPlaceholder();
			}
		} else {
			imagePanel.drawImageOnly();
		}
		
	    if (showHeatmap) {
	        imagePanel.drawHeatmapPlaceholder();
	    }

	    if (showPath) {
	        imagePanel.drawPathPlaceholder();
	    }

	    // markers always on top
	    if (startX != 0 || startY != 0) {
	        imagePanel.drawStartPoint(startX, startY);
	    }

	    if (endX != 0 || endY != 0) {
	        imagePanel.drawEndPoint(endX, endY);
	    }
	}

}
