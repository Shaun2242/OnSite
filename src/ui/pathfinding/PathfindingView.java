package ui.pathfinding;

import graph.Node;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import controller.AppController;
import data_structures.CustomList;

/**
 * PathfindingView acts as the main UI container for the pathfinding module.
 * 
 * It composes the ImagePanel (map rendering and interaction layer)
 * and the PathFindingControlPanel (user controls) into a single BorderPane layout.
 * 
 * This class serves as the bridge between the AppController and the UI,
 * delegating rendering and user interaction updates to the appropriate panels.
 */
public class PathfindingView {

    private BorderPane view;
    private AppController controller;

    private ImagePanel imagePanel;
    private PathFindingControlPanel controlPanel;

    /**
     * Constructs the PathfindingView and initializes all UI components.
     *
     * @param controller the main application controller responsible for handling logic
     */
    public PathfindingView(AppController controller) {
        this.controller = controller;
        this.imagePanel = new ImagePanel();
        imagePanel.setController(controller);
        build();
    }

    /**
     * Builds and assembles the UI layout by combining the image panel and control panel
     * into a BorderPane structure.
     */
    private void build() {

        view = new BorderPane();

        controlPanel = new PathFindingControlPanel(controller);

        view.setCenter(imagePanel.getView());
        view.setRight(controlPanel.getView());

        view.setStyle("-fx-background-color: #bdc3c7;");
    }

    /**
     * Returns the root JavaFX node of this view.
     *
     * @return the BorderPane representing the full pathfinding UI
     */
    public BorderPane getView() {
        return view;
    }

    /**
     * Renders the uploaded image onto the canvas.
     *
     * @param image the JavaFX Image to display
     */
    public void renderImage(Image image) {
        imagePanel.setImage(image);
    }

    /**
     * Renders a graph overlay on top of the image panel.
     *
     * @param graph the graph structure representing nodes and edges
     */
    public void renderGraph(graph.Graph<graph.Node> graph) {

        imagePanel.clearCanvas();

        if (graph != null) {
            imagePanel.drawGraph(graph);
        } else {
            imagePanel.drawGraphPlaceholder();
        }
    }

    /**
     * Displays a placeholder indicating that no graph is currently available.
     */
    public void renderGraphPlaceholder() {
        imagePanel.clearCanvas();
        imagePanel.drawGraphPlaceholder();
    }

    /**
     * Displays only the image without overlays or graph data.
     */
    public void renderImageOnly() {
        imagePanel.drawImageOnly();
    }

    /**
     * Resets the canvas to its initial empty state and clears all overlays,
     * markers, and drawn elements.
     */
    public void resetCanvas() {

        imagePanel.resetView();
        imagePanel.clearMarkers();
        imagePanel.clearCanvas();
        imagePanel.redraw();
    }

    /**
     * Draws the selected end point on the canvas.
     *
     * @param x the x-coordinate of the end point
     * @param y the y-coordinate of the end point
     */
    public void drawEndPoint(double x, double y) {
        imagePanel.drawEndPoint(x, y);
    }

    /**
     * Draws the selected start point on the canvas.
     *
     * @param x the x-coordinate of the start point
     * @param y the y-coordinate of the start point
     */
    public void drawStartPoint(double x, double y) {
        imagePanel.drawStartPoint(x, y);
    }

    /**
     * Renders the computed path as a sequence of connected nodes.
     *
     * @param path list of nodes representing the computed shortest path
     */
    public void drawPath(CustomList<Node> path) {
        imagePanel.drawPath(path);
    }
    
    public void showLoader(String message) {
        imagePanel.showLoader(message);
    }

    public void hideLoader() {
        imagePanel.hideLoader();
    }
    
    
}