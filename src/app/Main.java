package app;

import controller.AppController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import ui.MainWindow;

public class Main extends Application{	
	
	private AppController controller;
	private MainWindow mainWindow;

	@Override
	public void start(Stage primaryStage) throws Exception {

	    // 1. Create controller
	    controller = new AppController();

	    // 2. Create main window
	    mainWindow = new MainWindow(controller);

	    // 3. Inject main window into controller
	    controller.setMainWindow(mainWindow);

	    // 4. IMPORTANT: Load Home screen first
	    controller.showHome();

	    // 5. Create scene
	    Scene scene = new Scene(mainWindow.getRoot(), 1000, 600);

	    primaryStage.setTitle("OnSite - Emergency Routing System");
	    primaryStage.setScene(scene);
	    primaryStage.show();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);		 
		 
	}
	
	
}
