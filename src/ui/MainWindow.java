package ui;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

public class MainWindow {
	
	private BorderPane root;
	private AppController controller;
	
	private Label statusBar;

	public MainWindow(AppController controller) {
		this.controller = controller;
		buildLayout();
	}

	private void buildLayout() {

		root = new BorderPane();

		// ===============================
		// Top Header (GLOBAL)
		// ===============================
		Label title = new Label("OnSite - Emergency Routing Simulator");
		title.setFont(new Font("Arial", 20));
		title.setStyle("-fx-text-fill: white;");
	    
		HBox header = new HBox(title);
		header.setPadding(new Insets(10));
		header.setStyle("-fx-background-color: #2c3e50;");

		// ===============================
		// Bottom Status Bar (GLOBAL)
		// ===============================
		statusBar = new Label("Ready");
		statusBar.setPadding(new Insets(8));
		statusBar.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: #2c3e50;");

		// ===============================
		// Layout Setup
		// ===============================
		root.setTop(header);
		root.setBottom(statusBar);

		// Center + Right will be dynamic now
		root.setStyle("-fx-background-color: #bdc3c7;");
	}

	// ===============================
	// Dynamic View Setters
	// ===============================

	public void setCenterView(Node view) {
		root.setCenter(view);
	}

	public void setRightView(Node view) {
		root.setRight(view);
	}

	// ===============================
	// Get Root
	// ===============================
	public BorderPane getRoot() {
		return root;
	}

	// ===============================
	// Status Bar Control
	// ===============================
	public void updateStatus(String message) {
		statusBar.setText(message);
	}

	public void resetView() {
		statusBar.setText("Ready");
	}

	// ===============================
	// Clear Dynamic Views (for reset/navigation)
	// ===============================
	public void clearViews() {
		root.setCenter(null);
		root.setRight(null);
	}
}