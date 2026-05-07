package ui.similarity;

import java.io.File;

import controller.AppController;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SimilarityControlPanel {

    private VBox root;
    private Label inputSection;
    private Label graphSection;
    private Label similaritySection;
    private Label utilitySection;
    
    private Button uploadImage1Btn;
    private Button uploadImage2Btn;
    private Button generateGraphsBtn;
    private Button viewGraphsBtn;
    private Button runSimilarityBtn;
    private Button resetBtn;
    
    private AppController controller;
    

    public SimilarityControlPanel(AppController controller) {
        this.controller = controller;
        build();
        bindActions();
    }

    private void build() {
        root = new VBox(10);
        
        inputSection = createSectionLabel("Input");
        graphSection = createSectionLabel("Graph");
        similaritySection = createSectionLabel("Similarity");
        utilitySection = createSectionLabel("Utilities");
        
        uploadImage1Btn = createButton("Upload Image 1");
        uploadImage2Btn = createButton("Upload Image 2");

        generateGraphsBtn = createButton("Generate Graphs");
        viewGraphsBtn = createButton("View Graphs");
        runSimilarityBtn = createButton("View Similarity");
        resetBtn = createButton("Reset");
        

        root.setStyle(
            "-fx-background-color: #34495e;" +
            "-fx-padding: 15;"
        );
        
        root.getChildren().addAll(

        	    inputSection,
        	    uploadImage1Btn,
        	    uploadImage2Btn,

        	    graphSection,
        	    generateGraphsBtn,
        	    viewGraphsBtn,

        	    similaritySection,
        	    runSimilarityBtn,

        	    utilitySection,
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
        Button button = new Button(text);

        button.setMaxWidth(Double.MAX_VALUE);

        button.setStyle(
                "-fx-background-color: #1abc9c;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 6 10 6 10;"
            );

            button.setOnMouseEntered(e ->
                button.setStyle(
                    "-fx-background-color: #16a085;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-padding: 6 10 6 10;"
                )
            );

            button.setOnMouseExited(e ->
                button.setStyle(
                    "-fx-background-color: #1abc9c;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-padding: 6 10 6 10;"
                )
            );

        return button;
    }
    
    private void bindActions() {

        uploadImage1Btn.setOnAction(e -> {
            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Select Image 1");

            fileChooser.getExtensionFilters().addAll(
                new javafx.stage.FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
            );

            File file = fileChooser.showOpenDialog(new javafx.stage.Stage());

            if (file != null) {
                controller.uploadImage(1, file);
            }
        });

        uploadImage2Btn.setOnAction(e -> {
            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Select Image 2");

            fileChooser.getExtensionFilters().addAll(
                new javafx.stage.FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
            );

            File file = fileChooser.showOpenDialog(new javafx.stage.Stage());

            if (file != null) {
                controller.uploadImage(2, file);
            }
        });

        generateGraphsBtn.setOnAction(e -> controller.generateSimilarityGraphs());
        viewGraphsBtn.setOnAction(e -> controller.viewSimilarityGraphs());

        runSimilarityBtn.setOnAction(e ->
            System.out.println("Similarity execution placeholder")
        );

        resetBtn.setOnAction(e -> controller.resetSimilarity());
    }
       

    
}