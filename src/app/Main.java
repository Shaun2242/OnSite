package app;

import controller.AppController;
import graph.Graph;
import graph.Node;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import ui.MainWindow;

public class Main extends Application{	
	
	private AppController controller;
	private MainWindow mainWindow;

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		//instantiate controller
		controller = new AppController();
		
		//pass controller to UI
		mainWindow = new MainWindow(controller);
		
		//inject UI into controller 
		controller.setMainWindow(mainWindow);
		controller.setImagePanel(mainWindow.getImagePanel());
		
		Scene scene = new Scene(mainWindow.getRoot(), 1000, 600);
		
		primaryStage.setTitle("Onsite - Emergency Routing System");
		primaryStage.setScene(scene);
		primaryStage.show();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);		 
		 
	}
	
	
}
