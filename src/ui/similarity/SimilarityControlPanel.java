package ui.similarity;

import java.io.File;

import controller.AppController;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Control panel for the similarity module.
 * Handles user actions such as image uploads, graph generation,
 * similarity analysis, and resetting the workspace.
 */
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

    /**
     * Constructs the similarity control panel and binds it to the main controller.
     *
     * @param controller the application controller used to handle actions
     */
    public SimilarityControlPanel(AppController controller) {
        this.controller = controller;
        build();
    }

    /**
     * Builds the UI layout of the control panel including all buttons,
     * section headers, and action bindings.
     */
    private void build() {

        root = new VBox(14);
        root.setStyle(
            "-fx-background-color: #1e293b;" +
            "-fx-padding: 16;"
        );

        inputSection = createSectionLabel("INPUT SOURCES");
        graphSection = createSectionLabel("GRAPH PROCESSING");
        similaritySection = createSectionLabel("SIMILARITY ANALYSIS");
        utilitySection = createSectionLabel("UTILITIES");

        uploadImage1Btn = createButton("Upload Image 1", "secondary");
        uploadImage2Btn = createButton("Upload Image 2", "secondary");

        generateGraphsBtn = createButton("Generate Graphs", "secondary");
        viewGraphsBtn = createButton("View Graphs", "secondary");

        runSimilarityBtn = createButton("Analyze Similarity", "secondary");

        resetBtn = createButton("Reset Workspace", "secondary");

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

    /**
     * Returns the root JavaFX node for this control panel.
     *
     * @return VBox containing the control panel UI
     */
    public VBox getView() {
        return root;
    }

    /**
     * Creates a styled section label used as a header inside the panel.
     *
     * @param text the label text
     * @return a styled Label node
     */
    private Label createSectionLabel(String text) {

        Label label = new Label(text);

        label.setStyle(
            "-fx-text-fill: #94a3b8;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 11px;" +
            "-fx-letter-spacing: 1px;"
        );

        return label;
    }

    /**
     * Creates a styled button with hover effects based on type.
     *
     * @param text the button text
     * @param type styling type (primary, secondary, danger)
     * @return configured Button instance
     */
    @SuppressWarnings("unused")
	private Button createButton(String text, String type) {

        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);

        String base = "-fx-font-weight: bold; -fx-padding: 7 10 7 10; -fx-cursor: hand;";

        switch (type) {

            case "primary":
                btn.setStyle(base +
                    "-fx-background-color: #10b981;" +
                    "-fx-text-fill: white;"
                );
                break;

            case "secondary":
                btn.setStyle(base +
                    "-fx-background-color: #334155;" +
                    "-fx-text-fill: #e2e8f0;"
                );
                break;

            case "danger":
                btn.setStyle(base +
                    "-fx-background-color: #334155;" +
                    "-fx-text-fill: #f87171;"
                );
                break;
        }

        btn.setOnMouseEntered(e -> btn.setStyle(base + hoverStyle(type, true)));
        btn.setOnMouseExited(e -> btn.setStyle(base + hoverStyle(type, false)));

        return btn;
    }

    /**
     * Returns hover style CSS based on button type and hover state.
     *
     * @param type button style type
     * @param hover whether hover state is active
     * @return CSS style string
     */
    private String hoverStyle(String type, boolean hover) {

        if (type.equals("primary")) {
            return "-fx-background-color: " + (hover ? "#059669" : "#10b981") + "; -fx-text-fill: white;";
        }

        if (type.equals("danger")) {
            return "-fx-background-color: #475569; -fx-text-fill: #f87171;";
        }

        return "-fx-background-color: " + (hover ? "#475569" : "#334155") + "; -fx-text-fill: #e2e8f0;";
    }

    /**
     * Binds all UI buttons to their corresponding controller actions.
     * Handles file selection and user interaction logic.
     */
    @SuppressWarnings("unused")
	private void bindActions() {

        uploadImage1Btn.setOnAction(e -> {

            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Select Image 1");

            fileChooser.getExtensionFilters().addAll(
                new javafx.stage.FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
            );

            File file = fileChooser.showOpenDialog(new javafx.stage.Stage());

            if (file != null) controller.uploadImage(1, file);
        });

        uploadImage2Btn.setOnAction(e -> {

            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Select Image 2");

            fileChooser.getExtensionFilters().addAll(
                new javafx.stage.FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
            );

            File file = fileChooser.showOpenDialog(new javafx.stage.Stage());

            if (file != null) controller.uploadImage(2, file);
        });

        generateGraphsBtn.setOnAction(e -> controller.generateSimilarityGraphs());
        viewGraphsBtn.setOnAction(e -> controller.viewSimilarityGraphs());

        runSimilarityBtn.setOnAction(e -> controller.runSimilarityAction());
        resetBtn.setOnAction(e -> controller.resetSimilarity());
    }
}