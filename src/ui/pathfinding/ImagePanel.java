package ui.pathfinding;

import controller.AppController;
import data_structures.CustomList;
import graph.Edge;
import graph.Graph;
import graph.Node;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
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
    
    private boolean loading = false;
    
    private StackPane loaderOverlay;
    private ProgressIndicator loaderSpinner;
    private Label loaderLabel;

    public ImagePanel() {
        build();
    }

    /**
     * Initializes the canvas UI, styling, and mouse interaction handlers.
     * Sets up the default blueprint view when no image is loaded.
     */
    private void build() {

        root = new StackPane();
        root.setAlignment(Pos.CENTER);

        root.setStyle(
            "-fx-background-color: #f8fafc;" +
            "-fx-border-color: #cbd5e1;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-style: solid;"
        );

        canvas = new Canvas(700, 500);
        gc = canvas.getGraphicsContext2D();

        buildLoaderOverlay();

        root.getChildren().addAll(canvas, loaderOverlay);

        drawBlueprintState();

        canvas.setOnMouseClicked(e -> {

            if (loading) {
                return;
            }

            if (controller != null) {
                controller.handleCanvasClick(e.getX(), e.getY());
            }
        });
    }

    /**
     * Draws the default blueprint/grid state shown before any image is loaded.
     */
    private void drawBlueprintState() {

        gc.setFill(Color.web("#94a3b8"));
        gc.setFont(Font.font("Arial", 16));
        gc.fillText("OnSite GIS Canvas", 20, 30);

        gc.setFill(Color.web("#64748b"));
        gc.setFont(Font.font("Arial", 13));
        gc.fillText("Upload a map image to begin routing simulation", 20, 55);

        gc.setStroke(Color.web("#e2e8f0"));
        gc.setLineWidth(0.5);

        for (int i = 0; i < canvas.getWidth(); i += 40) {
            gc.strokeLine(i, 0, i, canvas.getHeight());
        }

        for (int i = 0; i < canvas.getHeight(); i += 40) {
            gc.strokeLine(0, i, canvas.getWidth(), i);
        }
    }

    /**
     * Returns the root container for embedding into JavaFX layouts.
     *
     * @return StackPane root view
     */
    public StackPane getView() {
        return root;
    }

    /**
     * Returns the underlying canvas used for rendering graphics.
     *
     * @return Canvas object
     */
    public Canvas getCanvas() {
        return canvas;
    }

    /**
     * Returns the graphics context used for drawing operations.
     *
     * @return GraphicsContext instance
     */
    public GraphicsContext getGraphicsContext() {
        return gc;
    }

    /**
     * Sets the currently loaded image and triggers a redraw.
     *
     * @param image image to render on the canvas
     */
    public void setImage(Image image) {
        this.currentImage = image;
        redraw();
    }

    /**
     * Returns the currently loaded image.
     *
     * @return current Image or null if none loaded
     */
    public Image getImage() {
        return currentImage;
    }

    /**
     * Redraws the entire canvas including image and overlays.
     * Used whenever state changes (image, markers, or path).
     */
    public void redraw() {
        clearCanvas();

        if (currentImage == null) {
            drawBlueprintState();
        } else {
            drawImage();
        }

        drawMarkers();
    }

    /**
     * Draws start and end point markers on the canvas.
     */
    private void drawMarkers() {

        if (startX != -1 && startY != -1) {
            gc.setFill(Color.web("#22c55e"));
            gc.fillOval(startX - 5, startY - 5, 10, 10);
        }

        if (endX != -1 && endY != -1) {
            gc.setFill(Color.web("#ef4444"));
            gc.fillOval(endX - 5, endY - 5, 10, 10);
        }
    }

    /**
     * Clears the entire canvas content.
     */
    void clearCanvas() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    /**
     * Draws a placeholder message when no image is available.
     */
    private void drawPlaceholder() {
        gc.setFont(new Font("Arial", 16));
        gc.fillText("Canvas Ready - No Image Loaded", 20, 30);
    }

    /**
     * Draws the currently loaded image while maintaining aspect ratio.
     */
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

    /**
     * Draws the selected start point on the canvas.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     */
    public void drawStartPoint(double x, double y) {
        this.startX = x;
        this.startY = y;
        redraw();
    }

    /**
     * Draws the selected end point on the canvas.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     */
    public void drawEndPoint(double x, double y) {
        this.endX = x;
        this.endY = y;
        redraw();
    }

    /**
     * Draws the computed shortest path between nodes.
     *
     * @param path list of nodes representing the path
     */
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

        gc.setStroke(Color.web("#3b82f6"));
        gc.setLineWidth(4);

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

    /**
     * Draws a placeholder representation of the graph layer.
     */
    public void drawGraphPlaceholder() {
        gc.setFill(Color.GRAY);
        gc.setFont(new Font("Arial", 14));
        gc.fillText("Graph Layer (placeholder)", 20, 80);
    }

    /**
     * Draws a placeholder representation of the path layer.
     */
    public void drawPathPlaceholder() {
        gc.setFill(Color.GRAY);
        gc.setFont(new Font("Arial", 14));
        gc.fillText("Path Layer (placeholder)", 20, 110);
    }

    /**
     * Draws only the base image without overlays.
     */
    public void drawImageOnly() {
        clearCanvas();

        if (currentImage == null) {
            drawPlaceholder();
            return;
        }

        drawImage();
    }

    /**
     * Renders a graph structure visually on the canvas.
     *
     * @param graphData graph containing nodes and edges
     */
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

    /**
     * Resets the canvas state including image, markers, and path data.
     */
    public void resetView() {

        currentImage = null;

        startX = -1;
        startY = -1;

        endX = -1;
        endY = -1;

        clearCanvas();
        drawBlueprintState();
    }

    /**
     * Injects the controller to enable event communication.
     *
     * @param controller application controller instance
     */
    public void setController(AppController controller) {
        this.controller = controller;
    }

    /**
     * Clears all start/end markers from the canvas.
     */
    public void clearMarkers() {

        startX = -1;
        startY = -1;

        endX = -1;
        endY = -1;

        redraw();
    }

    /**
     * Refreshes the canvas overlays including markers and redraw state.
     */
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
    
    private void buildLoaderOverlay() {

        loaderOverlay = new StackPane();

        loaderOverlay.setVisible(false);

        loaderOverlay.setStyle(
            "-fx-background-color: rgba(15, 23, 42, 0.72);"
        );

        loaderSpinner = new ProgressIndicator();
        loaderSpinner.setPrefSize(70, 70);

        loaderLabel = new Label("Processing...");
        loaderLabel.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 15px;" +
            "-fx-font-weight: bold;"
        );

        VBox loaderBox = new VBox(15, loaderSpinner, loaderLabel);
        loaderBox.setAlignment(Pos.CENTER);

        loaderOverlay.getChildren().add(loaderBox);
    }
    
    public void showLoader(String message) {

        loading = true;

        loaderLabel.setText(message);

        loaderOverlay.setVisible(true);
    }
    
    public void hideLoader() {

        loading = false;

        loaderOverlay.setVisible(false);
    }
    
    
}