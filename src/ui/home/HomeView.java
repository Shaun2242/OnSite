package ui.home;

import controller.AppController;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class HomeView {

    private StackPane view;
    private AppController controller;

    public HomeView(AppController controller) {
        this.controller = controller;
        build();
    }

    /**
     * Builds the Home screen UI including title, subtitle,
     * and navigation buttons for switching application modes.
     * Sets up event handlers for routing to other views.
     */
    @SuppressWarnings("unused")
    private void build() {

        view = new StackPane();

        VBox container = new VBox(18);
        container.setAlignment(Pos.CENTER);
        container.setStyle(
            "-fx-background-color: #f1f5f9;" +
            "-fx-padding: 50;"
        );

        Label title = new Label("OnSite System");
        title.setFont(new Font("Arial", 36));
        title.setStyle(
            "-fx-text-fill: #0f172a;" +
            "-fx-font-weight: bold;"
        );

        Label subtitle = new Label(
            "Emergency Routing & Spatial Intelligence Platform"
        );
        subtitle.setFont(new Font("Arial", 14));
        subtitle.setStyle(
            "-fx-text-fill: #64748b;" +
            "-fx-font-weight: normal;"
        );

        Button similarityBtn = createPrimaryButton("Similarity Mode");
        Button pathfindingBtn = createSecondaryButton("Pathfinding Mode");

        similarityBtn.setOnAction(e -> controller.showSimilarity());
        pathfindingBtn.setOnAction(e -> controller.showPathfinding());

        HBox buttonRow = new HBox(20, similarityBtn, pathfindingBtn);
        buttonRow.setAlignment(Pos.CENTER);

        container.getChildren().addAll(
            title,
            subtitle,
            buttonRow
        );

        view.getChildren().add(container);
    }

    /**
     * Creates a primary action button styled with a green theme.
     * Includes hover animations and click interaction effects.
     *
     * @param text label displayed on the button
     * @return styled primary Button instance
     */
    @SuppressWarnings("unused")
    private Button createPrimaryButton(String text) {

        Button btn = new Button(text);

        btn.setPrefSize(220, 45);

        btn.setStyle(
            "-fx-background-color: #10b981;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.2, 0, 3);"
        );

        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: #059669;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0.3, 0, 5);"
            );
            btn.setTranslateY(-2);
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: #10b981;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.2, 0, 3);"
            );
            btn.setTranslateY(0);
        });

        return btn;
    }

    /**
     * Creates a secondary action button styled with a dark slate theme.
     * Includes hover transitions for improved user interaction feedback.
     *
     * @param text label displayed on the button
     * @return styled secondary Button instance
     */
    @SuppressWarnings("unused")
    private Button createSecondaryButton(String text) {

        Button btn = new Button(text);

        btn.setPrefSize(220, 45);

        btn.setStyle(
            "-fx-background-color: #1e293b;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14;" +
            "-fx-background-radius: 10;"
        );

        btn.setOnMouseEntered(e -> {
            btn.setStyle(
                "-fx-background-color: #334155;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14;" +
                "-fx-background-radius: 10;"
            );
            btn.setTranslateY(-2);
        });

        btn.setOnMouseExited(e -> {
            btn.setStyle(
                "-fx-background-color: #1e293b;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14;" +
                "-fx-background-radius: 10;"
            );
            btn.setTranslateY(0);
        });

        return btn;
    }

    /**
     * Returns the root UI node of the Home view.
     *
     * @return JavaFX Node representing the Home screen
     */
    public Node getView() {
        return view;
    }
}