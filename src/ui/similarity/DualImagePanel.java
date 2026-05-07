package ui.similarity;

import graph.Edge;
import graph.Graph;
import graph.Node;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import data_structures.CustomList;

/**
 * DualImagePanel is a split-view UI component used in the similarity module.
 * 
 * It displays two images side-by-side and can optionally render graph
 * representations of each image for structural comparison.
 * 
 * This component is responsible purely for visualization and does not
 * contain business logic or similarity computation.
 */
public class DualImagePanel {

    private HBox root;

    private StackPane imagePane1;
    private StackPane imagePane2;

    private Region divider;

    private Image image1;
    private Image image2;

    private Graph<Node> graph1;
    private Graph<Node> graph2;
    
    private StackPane overlay1;
    private StackPane overlay2;

    ProgressIndicator loader;
      

    /**
     * Constructs the DualImagePanel and initializes the UI layout.
     */
    public DualImagePanel() {
        build();
    }

    /**
     * Builds the split-panel layout, initializes panes, styles,
     * and configures responsive resizing behavior.
     */
    private void build() {

        root = new HBox();

        imagePane1 = new StackPane();
        imagePane2 = new StackPane();

        divider = new Region();

        root.setStyle(
            "-fx-background-color: #e2e8f0;" +
            "-fx-padding: 0;"
        );

        imagePane1.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #cbd5e1;" +
            "-fx-border-width: 0 1 0 0;"
        );

        imagePane2.setStyle(
            "-fx-background-color: white;"
        );

        divider.setPrefWidth(1);
        divider.setStyle("-fx-background-color: #cbd5e1;");

        HBox.setHgrow(imagePane1, Priority.ALWAYS);
        HBox.setHgrow(imagePane2, Priority.ALWAYS);

        imagePane1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        imagePane2.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        imagePane1.setAlignment(Pos.CENTER);
        imagePane2.setAlignment(Pos.CENTER);

        // =========================
        // LOADER OVERLAYS (CENTERED)
        // =========================
        overlay1 = buildLoaderOverlay("Processing Image 1...");
        overlay2 = buildLoaderOverlay("Processing Image 2...");

        // important: overlay should NOT block layout flow permanently
        imagePane1.getChildren().addAll(overlay1);
        imagePane2.getChildren().addAll(overlay2);

        root.getChildren().addAll(imagePane1, divider, imagePane2);

        renderImages();
    }
 

    /**
     * Returns the root UI container for embedding in parent views.
     *
     * @return the HBox containing both image panes
     */
    public HBox getView() {
        return root;
    }

    /**
     * Sets the first image for display in the left pane.
     *
     * @param image the image to display
     */
    public void setImage1(Image image) {
        this.image1 = image;
        renderImages();
    }

    /**
     * Sets the second image for display in the right pane.
     *
     * @param image the image to display
     */
    public void setImage2(Image image) {
        this.image2 = image;
        renderImages();
    }

    /**
     * Returns the first image currently loaded.
     *
     * @return image1
     */
    public Image getImage1() {
        return image1;
    }

    /**
     * Returns the second image currently loaded.
     *
     * @return image2
     */
    public Image getImage2() {
        return image2;
    }

    /**
     * Renders both images into their respective panes.
     * If an image is missing, a placeholder label is shown instead.
     */
    public void renderImages() {
        renderImage1();
        renderImage2();
    }

    /**
     * Renders the first image or placeholder in the left pane.
     */
    private void renderImage1() {

    	imagePane1.getChildren().setAll(overlay1);

        if (image1 != null) {

            ImageView iv = new ImageView(image1);
            iv.setPreserveRatio(true);
            iv.setFitWidth(500);
            iv.setFitHeight(500);

            imagePane1.getChildren().add(iv);

        } else {

            Label placeholder = new Label("Image 1");
            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 16;");
            imagePane1.getChildren().add(placeholder);
        }
    }

    /**
     * Renders the second image or placeholder in the right pane.
     */
    private void renderImage2() {

    	imagePane2.getChildren().setAll(overlay2);

        if (image2 != null) {

            ImageView iv = new ImageView(image2);
            iv.setPreserveRatio(true);
            iv.setFitWidth(500);
            iv.setFitHeight(500);

            imagePane2.getChildren().add(iv);

        } else {

            Label placeholder = new Label("Image 2");
            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 16;");
            imagePane2.getChildren().add(placeholder);
        }
    }

    /**
     * Stores the graph representation for image 1.
     *
     * @param graph graph structure derived from image 1
     */
    public void setGraph1(Graph<Node> graph) {
        this.graph1 = graph;
    }

    /**
     * Stores the graph representation for image 2.
     *
     * @param graph graph structure derived from image 2
     */
    public void setGraph2(Graph<Node> graph) {
        this.graph2 = graph;
    }

    /**
     * Renders both graphs side-by-side in their respective panes.
     */
    public void renderGraphs() {
        renderGraph1();
        renderGraph2();
    }

    /**
     * Renders graph 1 or a placeholder if it is null.
     */
    private void renderGraph1() {

    	imagePane1.getChildren().setAll(overlay1);

        if (graph1 == null) {
            Label placeholder = new Label("Graph 1 not generated");
            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 14;");
            imagePane1.getChildren().add(placeholder);
            return;
        }

        drawGraph(graph1, imagePane1);
    }

    /**
     * Renders graph 2 or a placeholder if it is null.
     */
    private void renderGraph2() {

    	imagePane2.getChildren().setAll(overlay2);

        if (graph2 == null) {
            Label placeholder = new Label("Graph 2 not generated");
            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 14;");
            imagePane2.getChildren().add(placeholder);
            return;
        }

        drawGraph(graph2, imagePane2);
    }

    /**
     * Draws a graph visually onto a target pane using a canvas.
     *
     * @param graph the graph to render
     * @param targetPane the pane to draw into
     */
    private void drawGraph(Graph<Node> graph, Pane targetPane) {

        if (graph == null) return;

        javafx.scene.canvas.Canvas canvas = new javafx.scene.canvas.Canvas(500, 500);
        javafx.scene.canvas.GraphicsContext gc = canvas.getGraphicsContext2D();

        targetPane.getChildren().setAll(canvas);

        if (targetPane == imagePane1) {
            targetPane.getChildren().add(overlay1);
        }

        if (targetPane == imagePane2) {
            targetPane.getChildren().add(overlay2);
        }

        CustomList<Node> nodes = graph.getAllNodes();

        if (nodes == null || nodes.size() == 0) return;

        double width = canvas.getWidth();
        double height = canvas.getHeight();

        double maxX = 1.0;
        double maxY = 1.0;

        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            maxX = Math.max(maxX, n.getX());
            maxY = Math.max(maxY, n.getY());
        }

        double scaleX = width / maxX;
        double scaleY = height / maxY;

        gc.setStroke(javafx.scene.paint.Color.GRAY);
        gc.setLineWidth(0.8);

        for (int i = 0; i < nodes.size(); i++) {

            Node source = nodes.get(i);

            double sx = source.getX() * scaleX;
            double sy = source.getY() * scaleY;

            CustomList<Edge<Node>> edges = graph.getEdges(source);

            for (int j = 0; j < edges.size(); j++) {

                Node target = edges.get(j).getTarget();

                double tx = target.getX() * scaleX;
                double ty = target.getY() * scaleY;

                gc.strokeLine(sx, sy, tx, ty);
            }
        }

        gc.setFill(javafx.scene.paint.Color.RED);

        for (int i = 0; i < nodes.size(); i++) {

            Node n = nodes.get(i);

            double x = n.getX() * scaleX;
            double y = n.getY() * scaleY;

            gc.fillOval(x, y, 3, 3);
        }
    }
    
 
    private StackPane buildLoaderOverlay(String text) {

        StackPane loaderOverlay = new StackPane();

        loaderOverlay.setVisible(false);

        loaderOverlay.setStyle(
            "-fx-background-color: rgba(15, 23, 42, 0.72);"
        );

        ProgressIndicator loaderSpinner = new ProgressIndicator();
        loaderSpinner.setPrefSize(70, 70);

        Label loaderLabel = new Label(text);
        loaderLabel.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;"
        );

        VBox loaderBox = new VBox(15, loaderSpinner, loaderLabel);
        loaderBox.setAlignment(Pos.CENTER);

        loaderOverlay.getChildren().add(loaderBox);

        return loaderOverlay;
    }
    
    public void showGraphGenerationLoader(String message) {

        overlay1.setVisible(true);
        overlay2.setVisible(true);

        overlay1.toFront();
        overlay2.toFront();
    }

    public void hideGraphGenerationLoader() {

        overlay1.setVisible(false);
        overlay2.setVisible(false);
    }
    
    
    
    
}