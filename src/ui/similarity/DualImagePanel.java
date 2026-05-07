package ui.similarity;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class DualImagePanel {

    private HBox root;
    private StackPane imagePane1;
    private StackPane imagePane2;
    private Region divider;
    
    private Image image1;
    private Image image2;
    

    public DualImagePanel() {
        build();
    }       

    @SuppressWarnings("static-access")
	private void build() {

        root = new HBox();
        imagePane1 = new StackPane();
        imagePane2 = new StackPane();
        divider = new javafx.scene.layout.Region();
        
        divider.setPrefWidth(2);

        root.setStyle(
            "-fx-background-color: #bdc3c7;"
        );
        
        imagePane1.setStyle(
        	    "-fx-border-color: #2c3e50;" +
        	    "-fx-border-width: 2;" +
        	    "-fx-background-color: white;"
        	);
        
        imagePane2.setStyle(
        	    "-fx-border-color: #2c3e50;" +
        	    "-fx-border-width: 2;" +
        	    "-fx-background-color: white;"
        	);
        
        divider.setStyle(
        	    "-fx-background-color: #2c3e50;"
        	);
        
        imagePane1.setMinSize(0, 0);
        imagePane1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        root.setFillHeight(true);
        root.setHgrow(imagePane1, javafx.scene.layout.Priority.ALWAYS);
        root.setHgrow(imagePane2, javafx.scene.layout.Priority.ALWAYS);
        
        root.getChildren().addAll(
        	    imagePane1,
        	    divider,
        	    imagePane2
        	);
        
        
    }

    public HBox getView() {
        return root;
    }
    
    public void setImage1(Image image) {
        this.image1 = image;
        renderImages();
    }

    public void setImage2(Image image) {
        this.image2 = image;
        renderImages();
    }
    
    public Image getImage1() {
        return image1;
    }

    public Image getImage2() {
        return image2;
    }
    
    private void renderImage1() {

        imagePane1.getChildren().clear();

        if (image1 != null) {

            ImageView iv = new ImageView(image1);
            iv.setPreserveRatio(true);
            iv.setFitWidth(500);
            iv.setFitHeight(500);

            imagePane1.getChildren().add(iv);

        } else {

            Label placeholder =
                    new Label("Image 1");

            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 16;");

            imagePane1.getChildren().add(placeholder);
        }
    }
    
    private void renderImage2() {

        imagePane2.getChildren().clear();

        if (image2 != null) {

            ImageView iv = new ImageView(image2);
            iv.setPreserveRatio(true);
            iv.setFitWidth(500);
            iv.setFitHeight(500);

            imagePane2.getChildren().add(iv);

        } else {

            Label placeholder =
                    new Label("Image 2");

            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 16;");

            imagePane2.getChildren().add(placeholder);
        }
    }
    
    public void renderImages() {
        renderImage1();
        renderImage2();
    }
    
    
    
}