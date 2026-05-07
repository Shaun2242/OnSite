package ui.pathfinding;

import controller.AppController;
import data_structures.CustomList;
import graph.Edge;
import graph.Graph;
import graph.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class ImagePanel {

    private StackPane root;
    private Canvas canvas;
    private GraphicsContext gc;
    private Image currentImage;
    private AppController controller;
    
    private double startX = -1;
    private double startY = -1;

    private double endX = -1;
    private double endY = -1;

    public ImagePanel() {
        build();
    }

    private void build() {
        root = new StackPane();

        root.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #2c3e50;" +
            "-fx-border-width: 2;"
        );
        
        canvas = new Canvas(700, 500);
        gc = canvas.getGraphicsContext2D();

        root.getChildren().add(canvas);
        
        drawPlaceholder();
        
        canvas.setOnMouseClicked(e -> {
            if (controller != null) {
                controller.handleCanvasClick(e.getX(), e.getY());
            }
        });
    }

    public StackPane getView() {
        return root;
    }
    
    public Canvas getCanvas() {
        return canvas;
    }
    
    public GraphicsContext getGraphicsContext() {
        return gc;
    }
    
    public void setImage(Image image) {
        this.currentImage = image;
        redraw();
    }

    public Image getImage() {
        return currentImage;
    }   
    
    public void redraw() {
        clearCanvas();

        if (currentImage != null) {
            drawImage();
        } else {
            drawPlaceholder();
        }
       
        // draw START marker
        if (startX != -1 && startY != -1) {
            gc.setFill(Color.GREEN);
            gc.fillOval(startX - 3, startY - 3, 6, 6);
        }

        // draw END marker
        if (endX != -1 && endY != -1) {
            gc.setFill(Color.RED);
            gc.fillOval(endX - 3, endY - 3, 6, 6);
        }
    }
    
    void clearCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    private void drawPlaceholder() {
        gc.setFont(new Font("Arial", 16));
        gc.fillText("Canvas Ready - No Image Loaded", 20, 30);
    }

    private void drawImage() {

        double cw = canvas.getWidth();
        double ch = canvas.getHeight();

        double iw = currentImage.getWidth();
        double ih = currentImage.getHeight();

        double scale = Math.min(cw / iw, ch / ih);

        double dw = iw * scale;
        double dh = ih * scale;

        double x = (cw - dw) / 2;
        double y = (ch - dh) / 2;

        gc.drawImage(currentImage, x, y, dw, dh);
    }
    
    public void drawStartPoint(double x, double y) {
        this.startX = x;
        this.startY = y;

        gc.setFill(Color.GREEN);
        gc.fillOval(x - 3, y - 3, 10, 10);
    }
    
    public void drawEndPoint(double x, double y) {
        this.endX = x;
        this.endY = y;

        gc.setFill(Color.RED);
        gc.fillOval(x - 3, y - 3, 10, 10);
    }

    public void drawPath(CustomList<Node> path) {
        redraw();

        if (path == null || path.size() < 2 || currentImage == null) {
            return;
        }

        double cw = canvas.getWidth();
        double ch = canvas.getHeight();
        double iw = currentImage.getWidth();
        double ih = currentImage.getHeight();

        double scale = Math.min(cw / iw, ch / ih);
        double dw = iw * scale;
        double dh = ih * scale;
        double offsetX = (cw - dw) / 2.0;
        double offsetY = (ch - dh) / 2.0;

        gc.setStroke(Color.DODGERBLUE);
        gc.setLineWidth(5.2);

        for (int i = 0; i < path.size() - 1; i++) {
            Node a = path.get(i);
            Node b = path.get(i + 1);

            double ax = offsetX + (a.getX() * scale);
            double ay = offsetY + (a.getY() * scale);
            double bx = offsetX + (b.getX() * scale);
            double by = offsetY + (b.getY() * scale);

            gc.strokeLine(ax, ay, bx, by);
        }
    }
    
    public void drawGraphPlaceholder() {
        gc.setFill(Color.GRAY);
        gc.setFont(new Font("Arial", 14));
        gc.fillText("Graph Layer (placeholder)", 20, 80);
    }
    
    public void drawPathPlaceholder() {
        gc.setFill(Color.GRAY);
        gc.setFont(new Font("Arial", 14));
        gc.fillText("Path Layer (placeholder)", 20, 110);
    }
        
    
    public void drawImageOnly() {
        clearCanvas();

        if (currentImage == null) {
            drawPlaceholder();
            return;
        }

        drawImage();
    }   
    
    
	public void drawGraph(Graph<Node> graphData) {
		if (graphData == null) {
			drawGraphPlaceholder();
			return;
		}

		CustomList<Node> nodes = graphData.getAllNodes();
		if (nodes == null || nodes.size() == 0) {
			return;
		}

		double canvasWidth = canvas.getWidth();
		double canvasHeight = canvas.getHeight();
		double maxX = 1.0;
		double maxY = 1.0;

		for (int i = 0; i < nodes.size(); i++) {
			Node node = nodes.get(i);
			maxX = Math.max(maxX, node.getX());
			maxY = Math.max(maxY, node.getY());
		}

		double padding = 20.0;
		double usableWidth = Math.max(1.0, canvasWidth - (padding * 2));
		double usableHeight = Math.max(1.0, canvasHeight - (padding * 2));
		double scale = Math.min(usableWidth / maxX, usableHeight / maxY);
		double offsetX = padding;
		double offsetY = padding;

		gc.setStroke(Color.color(1.0, 0.35, 0.0, 0.30));
		gc.setLineWidth(0.6);
		for (int i = 0; i < nodes.size(); i++) {
			Node source = nodes.get(i);
			double sourceX = offsetX + (source.getX() * scale);
			double sourceY = offsetY + (source.getY() * scale);

			CustomList<Edge<Node>> edges = graphData.getEdges(source);
			for (int j = 0; j < edges.size(); j++) {
				Node target = edges.get(j).getTarget();
				double targetX = offsetX + target.getX() * scale;
				double targetY = offsetY + target.getY() * scale;
				gc.strokeLine(sourceX, sourceY, targetX, targetY);
			}
		}

		gc.setFill(Color.RED);
		for (int i = 0; i < nodes.size(); i++) {
			Node node = nodes.get(i);
			double mappedX = offsetX + node.getX() * scale;
			double mappedY = offsetY + node.getY() * scale;
			gc.fillOval(mappedX, mappedY, 1.2, 1.2);
		}
	}
	
	public void resetView() {
	    currentImage = null;
	    clearCanvas();
	    drawPlaceholder();
	}
	
	public void setController(controller.AppController controller) {
	    this.controller = controller;
	}
	
	public void clearMarkers() {
	    startX = -1;
	    startY = -1;
	    endX = -1;
	    endY = -1;

	    redraw();
	}
	
	public void refreshOverlay() {
	    redraw();

	    if (startX != -1 && startY != -1) {
	        gc.setFill(Color.RED);
	        gc.fillOval(startX - 3, startY - 3, 6, 6);
	    }

	    if (endX != -1 && endY != -1) {
	        gc.setFill(Color.BLUE);
	        gc.fillOval(endX - 3, endY - 3, 6, 6);
	    }
	}

}