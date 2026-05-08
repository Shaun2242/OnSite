package ui;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class MainWindow {

    private BorderPane root;
    private AppController controller;

    private HBox breadcrumbBar;

    private Label statusBar;

    public MainWindow(AppController controller) {
        this.controller = controller;
        buildLayout();
    }

    /**
     * Builds the main window layout including:
     * header, breadcrumb navigation, and status bar.
     * Initializes default UI styling and sets initial breadcrumb state.
     */
    private void buildLayout() {

        root = new BorderPane();

        Label title = new Label("OnSite");
        title.setFont(new Font("Arial", 18));
        title.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;"
        );

        breadcrumbBar = new HBox(5);
        breadcrumbBar.setPadding(new Insets(2, 0, 0, 0));

        VBox titleBlock = new VBox(2, title, breadcrumbBar);

        Region spacer = new Region();
        HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

        HBox header = new HBox(20, titleBlock, spacer);
        header.setPadding(new Insets(12));
        header.setStyle(
            "-fx-background-color: #0f172a;" +
            "-fx-border-color: #1e293b;" +
            "-fx-border-width: 0 0 1 0;"
        );

        statusBar = new Label("System Ready");
        statusBar.setPadding(new Insets(6, 12, 6, 12));
        statusBar.setStyle(
            "-fx-background-color: #e2e8f0;" +
            "-fx-text-fill: #0f172a;" +
            "-fx-font-size: 20;" +
            "-fx-font-weight: bold;"
        );

        Label dot = new Label("●");
        dot.setStyle("-fx-text-fill: #10b981; -fx-font-size: 15;");
        statusBar.setGraphic(dot);

        root.setTop(header);
        root.setBottom(statusBar);

        root.setStyle("-fx-background-color: #f1f5f9;");

        updateBreadcrumb("Home");
    }

    /**
     * Updates the breadcrumb navigation bar based on the provided path.
     * Each item becomes clickable except the last (current view).
     *
     * @param path hierarchical navigation path (e.g., Home → Pathfinding)
     */
    @SuppressWarnings("unused")
    public void updateBreadcrumb(String... path) {

        breadcrumbBar.getChildren().clear();

        for (int i = 0; i < path.length; i++) {

            String item = path[i];
            boolean isLast = (i == path.length - 1);

            Label node = new Label(item);

            node.setStyle(
                "-fx-text-fill: " + (isLast ? "#22c55e" : "#94a3b8") + ";" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: " + (isLast ? "default" : "hand") + ";"
            );

            if (!isLast) {
                node.setOnMouseClicked(e -> handleBreadcrumbClick(item));
            }

            breadcrumbBar.getChildren().add(node);

            if (i < path.length - 1) {
                Label sep = new Label(">");
                sep.setStyle("-fx-text-fill: #475569;");
                breadcrumbBar.getChildren().add(sep);
            }
        }
    }

    /**
     * Handles breadcrumb navigation clicks and routes to the appropriate controller view.
     *
     * @param item selected breadcrumb item
     */
    private void handleBreadcrumbClick(String item) {

        if (controller == null) return;

        switch (item.toLowerCase()) {

            case "home":
                controller.showHome();
                break;

            case "pathfinding":
                controller.showPathfinding();
                break;

            case "similarity":
                controller.showSimilarity();
                break;

            default:
                controller.showHome();
                break;
        }
    }

    /**
     * Sets the central content area of the main window.
     *
     * @param view JavaFX node to display in the center region
     */
    public void setCenterView(Node view) {
        root.setCenter(view);
    }

    /**
     * Sets the right-side panel of the main window.
     *
     * @param view JavaFX node to display in the right region
     */
    public void setRightView(Node view) {
        root.setRight(view);
    }

    /**
     * Returns the root BorderPane used as the main application layout.
     *
     * @return root layout container
     */
    public BorderPane getRoot() {
        return root;
    }

    /**
     * Updates the status bar message displayed at the bottom of the UI.
     *
     * @param message status message to display
     */
    public void updateStatus(String message) {
        statusBar.setText(message);

        Label dot = new Label("●");

        if (message.toLowerCase().contains("failed") || message.toLowerCase().contains("error")) {
            dot.setStyle("-fx-text-fill: #ef4444; -fx-font-size: 15;");
        } else if (message.toLowerCase().contains("ready") || message.toLowerCase().contains("success")) {
            dot.setStyle("-fx-text-fill: #22c55e; -fx-font-size: 15;");
        } else {
            dot.setStyle("-fx-text-fill: #f59e0b; -fx-font-size: 15;");
        }

        statusBar.setGraphic(dot);
    }

    /**
     * Resets the status bar to its default system-ready state.
     */
    public void resetView() {
        statusBar.setText("● System Ready");
    }

    /**
     * Clears both center and right UI panels, preparing for a new view.
     */
    public void clearViews() {
        root.setCenter(null);
        root.setRight(null);
    }
}