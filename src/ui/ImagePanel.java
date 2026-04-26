package ui;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;

public class ImagePanel {
	
	private StackPane view;
	private Canvas canvas;
	private AppController controller;
	private GraphicsContext gc;
	private Image currentImage;

	public ImagePanel(AppController controller) {
		// TODO Auto-generated constructor stub
		this.controller = controller;
		build();
	}
	

	private void build() {
		// TODO Auto-generated method stub
		view = new StackPane();
		canvas = new Canvas(700, 500);
		
		gc = canvas.getGraphicsContext2D();
		
		clearCanvas();
				
		canvas.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
			controller.handleCanvasClik(e.getX(), e.getY());
		});
		
		view.getChildren().add(canvas);
		
		//styling 
	    view.setPadding(new Insets(15));
	    view.setStyle(
	        "-fx-background-color: white;" +
	        "-fx-border-color: #7f8c8d;" +
	        "-fx-border-width: 2;"
	    );		
		
	}

	//Pipeline Structure
	public void clearCanvas() {
		// TODO Auto-generated method stub		
		gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());	
		
	}
	
	public void drawImagePlaceholder() {
		clearCanvas();
		gc.fillText("Image Layer (placeholder)", 20, 50);
	}
	
	public void drawGraphPlaceholder() {
	    gc.fillText("Graph Layer (placeholder)", 20, 80);
	}

	public void drawHeatmapPlaceholder() {
	    gc.fillText("Heatmap Layer (placeholder)", 20, 110);
	}

	public void drawPathPlaceholder() {
	    gc.fillText("Path Layer (placeholder)", 20, 140);
	}

	public void drawStartPoint(double x, double y) {
	    gc.fillText("Start Marker at (" + x + "," + y + ")", x, y);
	}
		
    public void drawEndPoint(double x, double y) {
        gc.fillText("End Marker at (" + x + "," + y + ")", x, y);
    }

	public StackPane getView() {
		// TODO Auto-generated method stub
		return view;
	}
	
	public Canvas getCanvas() {
		return canvas;
	}
	
	public void setImage(Image image) {
	    this.currentImage = image;
	    redraw();
	}


	public void redraw() {
		// TODO Auto-generated method stub
	    clearCanvas();

	    if (currentImage != null) {
	        drawImage();
	    } else {
	    	gc.setFont(new Font("Arial",16));
	        gc.fillText("Canvas Ready - No Image Loaded", 20, 30);
	    }
		
	}


	private void drawImage() {

	    double canvasWidth = canvas.getWidth();
	    double canvasHeight = canvas.getHeight();

	    double imageWidth = currentImage.getWidth();
	    double imageHeight = currentImage.getHeight();

	    // calculate scale
	    double scaleX = canvasWidth / imageWidth;
	    double scaleY = canvasHeight / imageHeight;

	    //maintain aspect ratio
	    double scale = Math.min(scaleX, scaleY); // maintain aspect ratio

	    double drawWidth = imageWidth * scale;
	    double drawHeight = imageHeight * scale;

	    // Center image
	    double x = (canvasWidth - drawWidth) / 2;
	    double y = (canvasHeight - drawHeight) / 2;

	    gc.drawImage(currentImage, x, y, drawWidth, drawHeight);
	}

}
