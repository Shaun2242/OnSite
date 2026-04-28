package controller;

import java.io.File;

import javafx.scene.image.Image;
import service.PathfindingService;
import service.SimilarityService;
import ui.ImagePanel;
import ui.MainWindow;
import java.io.FileInputStream;
import java.util.List;

import algorithms.pathfinding.Dijkstra;
import algorithms.pathfinding.AStar;
import algorithms.pathfinding.IPathfindingAlgorithm;
import graph.CustomList;
import graph.Graph;
import graph.Node;

public class AppController {
	
	private MainWindow mainWindow;
	private File loadedImage;
	private ImagePanel imagePanel;
	
	private boolean showGraph = false;
	private boolean showHeatmap = false;
	private boolean showPath = false;
	private Image image;
	
    private Graph graph;
    private final PathfindingService pathService;
    private final SimilarityService similarityService;
	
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
		
        this.pathService = new PathfindingService();
        this.similarityService = new SimilarityService();
		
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

	        image = new Image(new FileInputStream(file), 0, 0, true, true);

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
		// TODO Auto-generated method stub
		System.out.println("Generate Graph clicked");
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

 
    public double runSimilarity(Graph g1, Graph g2) {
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
	
	public void toggleGraph() {
		showGraph = !showGraph;
		updateStatus("Graph Layer: " + (showGraph? "ON" : "OFF"));
		redraw();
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
		
		//base layer
		imagePanel.setImage(image);
		
		//conditional layers
		if(showGraph) {
			imagePanel.drawGraphPlaceholder();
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
