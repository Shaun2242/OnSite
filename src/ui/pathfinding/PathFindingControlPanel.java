package ui.pathfinding;

import java.io.File;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Control panel for the Pathfinding module UI.
 * 
 * This class defines all user interaction controls such as:
 * uploading images, generating graphs, selecting start/end points,
 * and executing pathfinding operations.
 */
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

    /**
     * Constructs the PathFindingControlPanel and binds it to the main controller.
     *
     * @param controller the application controller handling logic and actions
     */
    public PathFindingControlPanel(AppController controller) {
        this.controller = controller;
        build();
    }

    /**
     * Builds the UI layout, initializes all buttons, labels,
     * and arranges them into structured sections.
     */
    private void build() {

        root = new VBox(12);
        root.setPadding(new Insets(12));
        root.setStyle(
            "-fx-background-color: #1e293b;" +
            "-fx-border-color: #334155;" +
            "-fx-border-width: 0 0 0 1;"
        );

        inputLabel = createSectionLabel("INPUT SOURCE");
        graphLabel = createSectionLabel("GRAPH PROCESSING");
        pathLabel = createSectionLabel("ROUTING TOOLS");
        utilLabel = createSectionLabel("UTILITIES");

        uploadBtn = createButton("Upload Image");

        generateGraphBtn = createButton("Generate Graph");
        viewGraphBtn = createButton("View Graph");

        selectStartBtn = createButton("Select Start");
        selectEndBtn = createButton("Select End");
        findPathBtn = createButton("Find Path");

        resetBtn = createButton("Reset Workspace");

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

    /**
     * Returns the root VBox node for embedding this control panel in the UI.
     *
     * @return the root layout container
     */
    public VBox getView() {
        return root;
    }

    /**
     * Creates a styled section label used for grouping UI controls.
     *
     * @param text the label text
     * @return a styled Label node
     */
    private Label createSectionLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
            "-fx-text-fill: #94a3b8;" +
            "-fx-font-size: 10;" +
            "-fx-font-weight: bold;" +
            "-fx-letter-spacing: 1;"
        );
        return label;
    }

    /**
     * Creates a styled button with hover effects for the UI.
     *
     * @param text the button text
     * @return a styled Button node
     */
    @SuppressWarnings("unused")
	private Button createButton(String text) {

        Button btn = new Button(text);

        btn.setMaxWidth(Double.MAX_VALUE);

        btn.setStyle(
            "-fx-background-color: #334155;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 8 10 8 10;" +
            "-fx-background-radius: 8;"
        );

        btn.setOnMouseEntered(e ->
            btn.setStyle(
                "-fx-background-color: #475569;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 8 10 8 10;" +
                "-fx-background-radius: 8;"
            )
        );

        btn.setOnMouseExited(e ->
            btn.setStyle(
                "-fx-background-color: #334155;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 8 10 8 10;" +
                "-fx-background-radius: 8;"
            )
        );

        return btn;
    }

    /**
     * Binds all UI buttons to their corresponding controller actions.
     *
     * Handles file upload, graph generation, pathfinding selection,
     * and reset operations.
     */
    @SuppressWarnings("unused")
	private void bindActions() {

        uploadBtn.setOnAction(e -> {

            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Select Map Image");

            fileChooser.getExtensionFilters().addAll(
                new javafx.stage.FileChooser.ExtensionFilter(
                    "Image Files", "*.png", "*.jpg", "*.jpeg"
                )
            );

            File file = fileChooser.showOpenDialog(new javafx.stage.Stage());

            if (file != null) {
                controller.uploadImage(file);
            }
        });

        selectStartBtn.setOnAction(e -> controller.enableStartSelection());
        selectEndBtn.setOnAction(e -> controller.enableEndSelection());

        findPathBtn.setOnAction(e -> controller.runPathfindingAction());

        generateGraphBtn.setOnAction(e -> controller.generateGraph());
        viewGraphBtn.setOnAction(e -> controller.viewGraph());

        resetBtn.setOnAction(e -> controller.resetPathfinding());
    }
}