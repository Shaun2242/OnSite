package ui.similarity;

import java.io.File;

import controller.AppController;
import graph.Graph;
import graph.Node;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class SimilarityView {

    private BorderPane root;
    private AppController controller;
    private StackPane imagePane1;
    private StackPane imagePane2;
    
    private DualImagePanel dualImagePanel;
    private SimilarityControlPanel controlPanel; 
    

    public SimilarityView(AppController controller) {
        this.controller = controller;
        build();
    }

    private void build() {

        root = new BorderPane();

        // =========================
        // HEADER
        // =========================
        Label titleLabel = new Label("Similarity Mode");
        titleLabel.setFont(new Font("Arial", 20));
        titleLabel.setStyle("-fx-text-fill: white;");

        Button homeButton = new Button("Home");
        homeButton.setStyle("-fx-background-color: #1abc9c; -fx-text-fill: white; -fx-font-weight: bold;");
        homeButton.setOnAction(e -> controller.showHome());

        HBox headerBar = new HBox(15, titleLabel, homeButton);
        headerBar.setPadding(new Insets(10));
        headerBar.setStyle("-fx-background-color: #2c3e50;");
        headerBar.setAlignment(Pos.CENTER_LEFT);

        // =========================
        // PANELS
        // =========================
        dualImagePanel = new DualImagePanel();
        controlPanel = new SimilarityControlPanel(controller);

        // inject view into controller (for live updates)
        controller.setSimilarityView(this);

        // =========================
        // LAYOUT
        // =========================
        root.setTop(headerBar);
        root.setCenter(dualImagePanel.getView());
        root.setRight(controlPanel.getView());

        root.setStyle("-fx-background-color: #bdc3c7;");
    }
    
    public void renderImages() {

        dualImagePanel.setImage1(controller.getImage1());
        dualImagePanel.setImage2(controller.getImage2());

        dualImagePanel.renderImages();
    }

	public BorderPane getView() {
		return root;
	}    
    
	public void renderGraphs(Graph<Node> g1, Graph<Node> g2) {

	    if (dualImagePanel == null) {
	        return;
	    }

	    dualImagePanel.setGraph1(g1);
	    dualImagePanel.setGraph2(g2);

	    dualImagePanel.renderGraphs();
	}
	
	public void renderGraphPlaceholders() {

	    if (dualImagePanel == null) {
	        return;
	    }

	    dualImagePanel.renderImages();
	    
	}
	
	
    
}