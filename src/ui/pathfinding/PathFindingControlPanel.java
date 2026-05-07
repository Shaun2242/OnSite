package ui.pathfinding;

import java.io.File;

import controller.AppController;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class PathFindingControlPanel {

    private VBox root;
    private Label inputLabel;
    private Label graphLabel;
    private Label pathLabel;
    private Label utilLabel;
    private Button uploadBtn;
    private Button selectStartBtn;
    private Button selectEndBtn;
    private Button findPathBtn;
    private Button generateGraphBtn;
    private Button viewGraphBtn;
    private Button resetBtn;
    private AppController controller;

    public PathFindingControlPanel(AppController controller) {
        this.controller = controller;   	
        build();
    }

    private void build() {
        root = new VBox(10);
        
        inputLabel = createSectionLabel("Input");
        graphLabel = createSectionLabel("Graph");
        pathLabel = createSectionLabel("Pathfinding");
        utilLabel = createSectionLabel("Utilities");
        
     
        
        uploadBtn = createButton("Upload Image");
        selectStartBtn = createButton("Select Start");
        selectEndBtn = createButton("Select End");
        findPathBtn = createButton("Find Path");
        generateGraphBtn = createButton("Generate Graph");
        viewGraphBtn = createButton("View Graph");
        resetBtn = createButton("Reset");
        
        findPathBtn.setDisable(true);
        selectEndBtn.setDisable(true);

        root.setStyle(
            "-fx-background-color: #34495e;" +
            "-fx-padding: 15;"
        );
        
        root.getChildren().addAll(
        	    inputLabel,
        	    uploadBtn,

        	    graphLabel,
        	    generateGraphBtn,
        	    viewGraphBtn,

        	    pathLabel,
        	    selectStartBtn,
        	    selectEndBtn,
        	    findPathBtn,

        	    utilLabel,
        	    resetBtn
        	);
        
        bindActions();
    }

    public VBox getView() {
        return root;
    }
    
    private Label createSectionLabel(String text) {
    	
        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill: #ecf0f1;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;"
            );

        return label;
    }
    
    private Button createButton(String text) {
        Button btn = new Button(text);

        btn.setMaxWidth(Double.MAX_VALUE);

        btn.setStyle(
            "-fx-background-color: #1abc9c;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 6 10 6 10;"
        );

        btn.setOnMouseEntered(e ->
            btn.setStyle(
                "-fx-background-color: #16a085;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 6 10 6 10;"
            )
        );

        btn.setOnMouseExited(e ->
            btn.setStyle(
                "-fx-background-color: #1abc9c;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 6 10 6 10;"
            )
        );

        return btn;
    }
    
    private void bindActions() {

    	uploadBtn.setOnAction(e -> {

    	    javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
    	    fileChooser.setTitle("Select Map Image");

    	    fileChooser.getExtensionFilters().addAll(
    	        new javafx.stage.FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
    	    );

    	    File file = fileChooser.showOpenDialog(new javafx.stage.Stage());

    	    if (file != null) {
    	        controller.uploadImage(file);
    	    }
    	});
    	
        selectStartBtn.setOnAction(e -> controller.enableStartSelection());

        selectEndBtn.setOnAction(e -> controller.enableEndSelection());

        findPathBtn.setOnAction(e -> controller.runPathfinding('a', null, null));

        generateGraphBtn.setOnAction(e -> controller.generateGraph());
        
        viewGraphBtn.setOnAction(e -> controller.viewGraph());

        resetBtn.setOnAction(e -> controller.resetPathfinding());
    }
    
    public void setStartButtonDisabled(boolean disabled) {
        selectStartBtn.setDisable(disabled);

        selectStartBtn.setStyle(disabled
            ? disabledStyle()
            : defaultStyle()
        );
    }
    
    public void setEndButtonDisabled(boolean disabled) {
        selectEndBtn.setDisable(disabled);

        selectEndBtn.setStyle(disabled
            ? disabledStyle()
            : defaultStyle()
        );
    }
    
    public void setFindPathButtonDisabled(boolean disabled) {
        findPathBtn.setDisable(disabled);

        findPathBtn.setStyle(disabled
            ? disabledStyle()
            : defaultStyle()
        );
    }
    
    private String defaultButtonStyle() {
        return "-fx-background-color: #1abc9c;" +
               "-fx-text-fill: white;" +
               "-fx-font-weight: bold;";
    }
    
    private String defaultStyle() {
        return "-fx-background-color: #1abc9c;" +
               "-fx-text-fill: white;" +
               "-fx-font-weight: bold;";
    }
    
    
    private String disabledStyle() {
        return "-fx-background-color: #7fdbca;" +
               "-fx-text-fill: white;" +
               "-fx-font-weight: bold;" +
               "-fx-opacity: 0.7;";
    }
    
}