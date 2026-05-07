package ui.similarity;

import data_structures.CustomList;
import graph.Edge;
import graph.Graph;
import graph.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class DualImagePanel {

    private HBox root;
    private StackPane imagePane1;
    private StackPane imagePane2;
    private Region divider;
    
    private Image image1;
    private Image image2;
    
    private graph.Graph<graph.Node> graph1;
    private graph.Graph<graph.Node> graph2;
    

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
    
    public void setGraph1(graph.Graph<graph.Node> graph) {
        this.graph1 = graph;
    }
    
    public void setGraph2(graph.Graph<graph.Node> graph) {
        this.graph2 = graph;
    }
    
    public void renderGraphs() {
        renderGraph1();
        renderGraph2();
    }
    
    private void renderGraph1() {

        imagePane1.getChildren().clear();

        if (graph1 == null) {
            Label placeholder = new Label("Graph 1 not generated");
            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 14;");
            imagePane1.getChildren().add(placeholder);
            return;
        }

        drawGraph(graph1, imagePane1);
    }
    
    private void renderGraph2() {

        imagePane2.getChildren().clear();

        if (graph2 == null) {
            Label placeholder = new Label("Graph 2 not generated");
            placeholder.setStyle("-fx-text-fill: #7f8c8d; -fx-font-size: 14;");
            imagePane2.getChildren().add(placeholder);
            return;
        }

        drawGraph(graph2, imagePane2);
    }
    
    private void drawGraph(Graph<Node> graph, Pane targetPane) {

        if (graph == null) return;

        javafx.scene.canvas.Canvas canvas = new javafx.scene.canvas.Canvas(500, 500);
        javafx.scene.canvas.GraphicsContext gc = canvas.getGraphicsContext2D();

        targetPane.getChildren().clear();
        targetPane.getChildren().add(canvas);

        CustomList<Node> nodes = graph.getAllNodes();

        if (nodes == null || nodes.size() == 0) return;

        double width = canvas.getWidth();
        double height = canvas.getHeight();

        double maxX = 1.0;
        double maxY = 1.0;

        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);
            maxX = Math.max(maxX, n.getX());
            maxY = Math.max(maxY, n.getY());
        }

        double scaleX = width / maxX;
        double scaleY = height / maxY;

        gc.setStroke(javafx.scene.paint.Color.GRAY);
        gc.setLineWidth(0.8);

        for (int i = 0; i < nodes.size(); i++) {

            Node source = nodes.get(i);

            double sx = source.getX() * scaleX;
            double sy = source.getY() * scaleY;

            CustomList<Edge<Node>> edges = graph.getEdges(source);

            for (int j = 0; j < edges.size(); j++) {

                Node target = edges.get(j).getTarget();

                double tx = target.getX() * scaleX;
                double ty = target.getY() * scaleY;

                gc.strokeLine(sx, sy, tx, ty);
            }
        }

        gc.setFill(javafx.scene.paint.Color.RED);

        for (int i = 0; i < nodes.size(); i++) {

            Node n = nodes.get(i);

            double x = n.getX() * scaleX;
            double y = n.getY() * scaleY;

            gc.fillOval(x, y, 3, 3);
        }
    }
    
    
}