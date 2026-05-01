package ui;

import java.io.File;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ControlPanel {
	
	private VBox view;
	private AppController controller;
	
	public ControlPanel(AppController controller){
		
		this.controller = controller;
		build();
		
	}

	private void build() {
		// TODO Auto-generated method stub
		view = new VBox(10);
	    view.setPadding(new Insets(15));

	    view.setStyle(
	        "-fx-background-color: #34495e;"
	    );
	    
	    // Section Titles
	    Label inputLabel = createSectionLabel("Input");
	    Label graphLabel = createSectionLabel("Graph");
	    Label pathLabel = createSectionLabel("Pathfinding");
	    Label viewLabel = createSectionLabel("View");
	    Label utilLabel = createSectionLabel("Utilities");	    
	    
	    // Buttons
	    Button uploadBtn = createButton("Upload Image");
	    Button graphBtn = createButton("Generate Graph");
	    Button classifyBtn = createButton("Run Similarity");
	    Button startBtn = createButton("Select Start");
	    Button endBtn = createButton("Select End");
	    Button pathBtn = createButton("Find Path");

	    Button toggleGraphBtn = createButton("View Graph"); // @shaun this was changed from toggle to view 
	    Button toggleHeatmapBtn = createButton("Toggle Heatmap");
	    Button togglePathBtn = createButton("Toggle Path");

	    Button resetBtn = createButton("Reset");		

		graphBtn.setOnAction(e -> controller.generateGraph());
		
		//to update
	    classifyBtn.setOnAction(e -> controller.runSimilarity(null, null));
	    
	    startBtn.setOnAction(e -> controller.enableStartSelection());
	    endBtn.setOnAction(e -> controller.enableEndSelection());
	    
	    //to update
	    pathBtn.setOnAction(e -> controller.runPathfinding('a', null, null));
	    
	    resetBtn.setOnAction(e -> controller.reset());
	    toggleGraphBtn.setOnAction(e -> controller.viewGraph());
	    toggleHeatmapBtn.setOnAction(e -> controller.toggleHeatmap());
	    togglePathBtn.setOnAction(e -> controller.togglePath());
	    
	    uploadBtn.setOnAction(e -> {
	    	
	    	FileChooser fileChooser = new FileChooser();
	    	fileChooser.setTitle("Select Map Image");
	    	
	    	fileChooser.getExtensionFilters().addAll(
	    			new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
	    	
	    	File file = fileChooser.showOpenDialog(new Stage());
	    	
	    	controller.uploadImage(file);
	    	
	    });
	    
	    //add buttons in pane
	    view.getChildren().addAll(
	            inputLabel, uploadBtn,
	            graphLabel, graphBtn, classifyBtn,
	            pathLabel, startBtn, endBtn, pathBtn,
	            viewLabel, toggleGraphBtn, toggleHeatmapBtn, togglePathBtn,
	            utilLabel, resetBtn
	    );
	     		
	}

	private Label createSectionLabel(String text) {
		// TODO Auto-generated method stub
	    Label label = new Label(text);
	    label.setFont(new Font("Arial", 14));
	    label.setStyle("-fx-text-fill: #ecf0f1; -fx-font-weight: bold;");
	    return label;
	}
	
	private Button createButton(String text) {
	    Button btn = new Button(text);
	    btn.setMaxWidth(Double.MAX_VALUE);
	    btn.setStyle(
	        "-fx-background-color: #1abc9c;" +
	        "-fx-text-fill: white;" +
	        "-fx-font-weight: bold;"
	    );
	    return btn;
	}

	public VBox getView() {
		// TODO Auto-generated method stub
		return view;
	}

}
