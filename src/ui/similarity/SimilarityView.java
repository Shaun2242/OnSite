package ui.similarity;

import controller.AppController;
import graph.Graph;
import graph.Node;
import javafx.scene.layout.BorderPane;

/**
 * Main view for the similarity module.
 * Coordinates the display of two images and their corresponding graphs,
 * and connects the UI layer with the application controller.
 */
public class SimilarityView {

    private BorderPane root;
    private AppController controller;

    private DualImagePanel dualImagePanel;
    private SimilarityControlPanel controlPanel;

    /**
     * Constructs the similarity view and links it to the main controller.
     *
     * @param controller the application controller responsible for logic handling
     */
    public SimilarityView(AppController controller) {
        this.controller = controller;
        build();
    }

    /**
     * Builds the UI layout by initializing panels and setting up the main border layout.
     * Also registers this view with the controller for updates.
     */
    private void build() {

        root = new BorderPane();

        dualImagePanel = new DualImagePanel();
        controlPanel = new SimilarityControlPanel(controller);

        controller.setSimilarityView(this);

        root.setCenter(dualImagePanel.getView());
        root.setRight(controlPanel.getView());

        root.setStyle("-fx-background-color: #bdc3c7;");
    }

    /**
     * Renders the currently loaded images from the controller
     * into the dual image display panel.
     */
    public void renderImages() {

        dualImagePanel.setImage1(controller.getImage1());
        dualImagePanel.setImage2(controller.getImage2());

        dualImagePanel.renderImages();
    }

    /**
     * Returns the root JavaFX node for this view.
     *
     * @return BorderPane containing the full similarity UI
     */
    public BorderPane getView() {
        return root;
    }

    /**
     * Renders two graphs side by side for similarity comparison.
     *
     * @param g1 graph for image 1
     * @param g2 graph for image 2
     */
    public void renderGraphs(Graph<Node> g1, Graph<Node> g2) {

                dualImagePanel.setGraph1(g1);
                dualImagePanel.setGraph2(g2);
                dualImagePanel.renderGraphs();
            
    }

    /**
     * Displays placeholder state for graphs when none are available.
     */
    public void renderGraphPlaceholders() {

        if (dualImagePanel == null) return;

        dualImagePanel.renderImages();
    }

    /**
     * Resets the entire similarity view by clearing images and graphs.
     * Restores the UI to its initial empty state.
     */
    public void resetView() {

        dualImagePanel.setImage1(null);
        dualImagePanel.setImage2(null);

        dualImagePanel.setGraph1(null);
        dualImagePanel.setGraph2(null);

        dualImagePanel.renderImages();
    }   

    
    public void showLoader(String message) {
    	dualImagePanel.showGraphGenerationLoader(message);
    }

    public void hideLoader() {
        dualImagePanel.hideGraphGenerationLoader();
    }
}