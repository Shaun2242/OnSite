package ui.pathfinding;

import graph.Edge;
import graph.Graph;
import graph.Node;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import java.io.File;
import controller.AppController;
import data_structures.CustomList;

public class PathfindingView {

    private BorderPane view;
    private AppController controller;

    private ImagePanel imagePanel;
    private PathFindingControlPanel controlPanel;

    public PathfindingView(AppController controller) {
    	this.controller = controller;
    	this.imagePanel = new ImagePanel();
    	imagePanel.setController(controller);
        build();
    }

    private void build() {

        view = new BorderPane();

        // =========================
        // HEADER
        // =========================
        Label title = new Label("Pathfinding Mode");
        title.setFont(new Font("Arial", 20));
        title.setStyle("-fx-text-fill: white;");

        Button homeBtn = new Button("Home");
        homeBtn.setStyle("-fx-background-color: #1abc9c; -fx-text-fill: white; -fx-font-weight: bold;");
        homeBtn.setOnAction(e -> controller.showHome());

        HBox header = new HBox(15, title, homeBtn);
        header.setPadding(new Insets(10));
        header.setStyle("-fx-background-color: #2c3e50;");
        header.setAlignment(Pos.CENTER_LEFT);

        // =========================
        // PANELS (COMPOSITION ONLY)
        // =========================
        imagePanel = new ImagePanel();
        controlPanel = new PathFindingControlPanel(controller);

        // =========================
        // LAYOUT ASSIGNMENT
        // =========================
        view.setTop(header);
        view.setCenter(imagePanel.getView());
        view.setRight(controlPanel.getView());

        view.setStyle("-fx-background-color: #bdc3c7;");
    }

	public BorderPane getView() {
		return view;
	}
    
    
	public void renderImage(Image image) {
	    imagePanel.setImage(image);
	}
	
	public void renderGraph(graph.Graph<graph.Node> graph) {
	    imagePanel.clearCanvas();

	    if (graph != null) {
	        imagePanel.drawGraph(graph);
	    } else {
	        imagePanel.drawGraphPlaceholder();
	    }
	}
	
	public void renderGraphPlaceholder() {
	    imagePanel.clearCanvas();
	    imagePanel.drawGraphPlaceholder();
	}
	
	public void renderImageOnly() {
	    imagePanel.drawImageOnly();
	}

	public void resetCanvas() {
	    imagePanel.resetView();
	}

	public void drawEndPoint(double x, double y) {
	    imagePanel.drawEndPoint(x, y);
	}

	public void drawStartPoint(double x, double y) {
	    imagePanel.drawStartPoint(x, y);
	}
	
	public void disableStartButton(boolean disabled) {
	    controlPanel.setStartButtonDisabled(disabled);
	}
	
	public void setEndButtonEnabled(boolean enabled) {
	    controlPanel.setEndButtonDisabled(!enabled);
	}
	
	public void setFindPathButtonEnabled(boolean enabled) {
	    controlPanel.setFindPathButtonDisabled(!enabled);
	}
	
	public void setStartButtonDisabled(boolean disabled) {
	    controlPanel.setStartButtonDisabled(disabled);
	}
	
	public void setEndButtonDisabled(boolean disabled) {
	    controlPanel.setEndButtonDisabled(disabled);
	}
	
	public void setFindPathButtonDisabled(boolean disabled) {
	    controlPanel.setFindPathButtonDisabled(disabled);
	}
	
	
}