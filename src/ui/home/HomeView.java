package ui.home;

import controller.AppController;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.Node;
import javafx.scene.text.Font;

public class HomeView {

    private StackPane view;
    private AppController controller;

    public HomeView(AppController controller) {
        this.controller = controller;
        build();
    }

    private void build() {

        view = new StackPane();

        // Title
        Label title = new Label("OnSite System");
        title.setFont(new Font("Arial", 28));
        title.setStyle("-fx-text-fill: #2c3e50;");

        // Buttons
        Button similarityBtn = createButton("Similarity Mode");
        Button pathfindingBtn = createButton("Pathfinding Mode");

        // Actions
        similarityBtn.setOnAction(e -> controller.showSimilarity());
        pathfindingBtn.setOnAction(e -> controller.showPathfinding());

        // Button layout (side by side)
        HBox buttonRow = new HBox(20, similarityBtn, pathfindingBtn);
        buttonRow.setAlignment(Pos.CENTER);

        // Main layout
        VBox layout = new VBox(30, title, buttonRow);
        layout.setAlignment(Pos.CENTER);

        view.getChildren().add(layout);
    }

    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(180);
        btn.setStyle(
            "-fx-background-color: #1abc9c;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 14;"
        );
        return btn;
    }

    public Node getView() {
        return view;
    }
}