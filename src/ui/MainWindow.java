package ui;

import controller.AppController;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

public class MainWindow {
	
	private BorderPane root;
	private AppController controller;
	
	private ImagePanel imagePanel;
	private ControlPanel controlPanel;	
	private Label statusBar;
	
	public MainWindow(AppController controller) {
		this.controller = controller;
		buildLayout();
	}	


	private void buildLayout() {
		// TODO Auto-generated method stub
		//UI components
		root = new BorderPane();
		imagePanel = new ImagePanel(controller);
		controlPanel = new ControlPanel(controller);
		
		//Top Header
	    Label title = new Label("OnSite - Emergency Routing Simulator");
	    title.setFont(new Font("Arial", 20));
	    title.setStyle("-fx-text-fill: white;");
	    
	    HBox header = new HBox(title);
	    header.setPadding(new Insets(10));
	    header.setStyle("-fx-background-color: #2c3e50;");		
		
		//Bottom - Status Bar
	    statusBar = new Label("Ready");
	    statusBar.setPadding(new Insets(8));
	    statusBar.setStyle("-fx-background-color: #ecf0f1; -fx-text-fill: #2c3e50;");
	    
	    
		
		//Layout
	    root.setCenter(imagePanel.getView());
	    root.setRight(controlPanel.getView());
	    root.setTop(header);
	    root.setBottom(statusBar);
	    
	    root.setStyle("-fx-background-color: #bdc3c7;");		
		
	}


	public BorderPane getRoot() {
		// TODO Auto-generated method stub		
		return root;
	}
	
	public void updateStatus(String message) {
		statusBar.setText(message);
	}
	
	public void resetView() {
		statusBar.setText("Ready");
	}


	public ImagePanel getImagePanel() {
		// TODO Auto-generated method stub
		return imagePanel;
	}

}
