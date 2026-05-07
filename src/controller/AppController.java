package controller;

import java.io.File;
import java.awt.image.BufferedImage;

import javafx.scene.image.Image;
import service.PathfindingService;
import service.SimilarityService;
import ui.MainWindow;
import ui.home.HomeView;
import ui.pathfinding.PathfindingView;
import ui.similarity.SimilarityView;
import data_structures.CustomList;
import graph.Graph;
import graph.Node;
import image.ImageGraphBuilder;
import image.ImageLoader;

public class AppController {

    // =========================================================
    // 🔵 CORE APP STATE
    // =========================================================

    private MainWindow mainWindow;

    private File loadedImage;
    private File similarityImageFile1;
    private File similarityImageFile2;

    private boolean showGraph = false;
    private boolean showPath = false;

    private Image image;
    private Image image1;
    private Image image2;

    private Graph<Node> graph;
    private Graph<Node> similarityGraph1;
    private Graph<Node> similarityGraph2;

    private final PathfindingService<Node> pathService;
    private final SimilarityService<Node> similarityService;
    private final ImageLoader imageLoader;
    private final ImageGraphBuilder imageGraphBuilder;
    

    private SimilarityView similarityView;
    private PathfindingView pathFindingView;
    
    private enum Mode {
        NONE,
        START,
        END
    }

    private Mode currentMode = Mode.NONE;

    private double startX, startY;
    private double endX, endY;
    
    private boolean startSelected = false;
    private boolean endSelected = false;

    // =========================================================
    // ⚙️ CONSTRUCTOR (INITIALIZATION)
    // =========================================================

    public AppController() {
        this.pathService = new PathfindingService<>();
        this.similarityService = new SimilarityService<>();
        this.imageLoader = new ImageLoader();
        this.imageGraphBuilder = new ImageGraphBuilder();
        this.graph = new Graph<>();
    }

    // =========================================================
    // 🔵 SHARED CONTROLLER LOGIC
    // =========================================================

    public void setMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    private void updateStatus(String message) {
        if (mainWindow != null) {
            mainWindow.updateStatus(message);
        }
        System.out.println(message);
    }

    // =========================================================
    // 🧭 NAVIGATION
    // =========================================================

    public void showHome() {
        if (mainWindow == null) return;

        mainWindow.clearViews();

        HomeView homeView = new HomeView(this);
        mainWindow.setCenterView(homeView.getView());

        updateStatus("Home");
    }

    public void showPathfinding() {
        if (mainWindow == null) return;

        mainWindow.clearViews();

        pathFindingView = new PathfindingView(this);
        mainWindow.setCenterView(pathFindingView.getView());

        updateStatus("Pathfinding Mode");
    }

    public void showSimilarity() {
        if (mainWindow == null) return;

        mainWindow.clearViews();

        similarityView = new SimilarityView(this);
        mainWindow.setCenterView(similarityView.getView());

        updateStatus("Similarity Mode");
    }

    // =========================================================
    // 🟢 PATHFINDING LOGIC
    // =========================================================


    // -------------------- Image Handling --------------------

    public void uploadImage(File file) {
        if (file == null) {
            updateStatus("No Image selected");
            return;
        }

        try {
            loadedImage = file;
            graph = null;
            image = new Image(file.toURI().toString(), false);

            updateStatus("Image loaded: " + file.getName());

            if (pathFindingView != null) {
                pathFindingView.renderImage(image);
            }

        } catch (Exception e) {
            updateStatus("Failed to load image");
            e.printStackTrace();
        }
    }

    public void uploadImage() {
        updateStatus("Upload triggered (waiting for file chooser)");
    }

    // -------------------- Graph --------------------

    public void generateGraph() {

        if (loadedImage == null) {
            updateStatus("Please upload an image before generating a graph");
            return;
        }

        try {

            BufferedImage bufferedImage =
                    imageLoader.loadImage(loadedImage.getAbsolutePath());

            graph = imageGraphBuilder.buildGraph(bufferedImage);

            updateStatus("Graph generated successfully from image");

        } 
        catch (Exception e) {

            graph = null;

            updateStatus("Failed to generate graph: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void viewGraph() {

        if (loadedImage == null) {
            updateStatus("Please upload an image first");
            return;
        }

        if (graph == null) {

            updateStatus("Please generate graph first");

            if (pathFindingView != null) {
                pathFindingView.renderGraphPlaceholder();
            }

            return;
        }

        showGraph = true;

        if (pathFindingView != null) {
            pathFindingView.renderGraph(graph);
        }

        updateStatus("Graph ready for rendering");
    }

    // -------------------- Interaction Modes --------------------

    public void enableStartSelection() {
        if (startSelected) {
            updateStatus("Start point already selected");
            return;
        }

        currentMode = Mode.START;

        if (pathFindingView != null) {
            pathFindingView.setStartButtonDisabled(true);
            pathFindingView.setEndButtonDisabled(false);
            pathFindingView.setFindPathButtonDisabled(true);
        }

        updateStatus("Start selection enabled");
    }
    
    public void enableEndSelection() {
        if (!startSelected) {
            updateStatus("Select start point first");
            return;
        }

        if (endSelected) {
            updateStatus("End point already selected");
            return;
        }

        currentMode = Mode.END;
        updateStatus("End selection enabled");
    }

    // -------------------- Canvas Click Handling --------------------

    public void handleCanvasClick(double x, double y) {
        switch (currentMode) {
                
            case START:
                startX = x;
                startY = y;
                startSelected = true;

                updateStatus("Start point set at (" + x + ", " + y + ")");

                if (pathFindingView != null) {
                    pathFindingView.drawStartPoint(x, y);
                    pathFindingView.setEndButtonDisabled(false);
                }

                currentMode = Mode.NONE;
                break;    

            case END:
                endX = x;
                endY = y;
                endSelected = true;

                updateStatus("End point set at (" + x + ", " + y + ")");

                if (pathFindingView != null) {
                    pathFindingView.drawEndPoint(x, y);
                }

                if (startSelected && endSelected) {
                    pathFindingView.setFindPathButtonDisabled(false);
                }

                currentMode = Mode.NONE;
                break;

            default:
                break;
        }
    }

    // -------------------- Pathfinding Algorithm --------------------

    public CustomList<Node> runPathfinding(char type, Node start, Node end) {
        return pathService.find(type, graph, start, end);
    }

    // -------------------- Reset --------------------

    public void resetPathfinding() {
        currentMode = Mode.NONE;

        startX = startY = 0;
        endX = endY = 0;

        startSelected = false;
        endSelected = false;

        graph = null;
        image = null;
        loadedImage = null;

        if (pathFindingView != null) {
            pathFindingView.resetCanvas();

            pathFindingView.setStartButtonDisabled(false);
            pathFindingView.setEndButtonDisabled(true);
            pathFindingView.setFindPathButtonDisabled(true);
        }

        updateStatus("Pathfinding reset");
    }
    // =========================================================
    // 🔴 SIMILARITY LOGIC
    // =========================================================

    // -------------------- Image Handling --------------------
    public void uploadImage(int index, File file) {

        if (file == null) {
            updateStatus("No Image selected");
            return;
        }

        try {

            Image image = new Image(file.toURI().toString(), false);

            if (index == 1) {

                similarityImageFile1 = file;
                image1 = image;

                updateStatus("Image 1 loaded: " + file.getName());
            } 
            else if (index == 2) {

                similarityImageFile2 = file;
                image2 = image;

                updateStatus("Image 2 loaded: " + file.getName());
            } 
            else {

                updateStatus("Invalid image index");
                return;
            }

            if (similarityView != null) {
                similarityView.renderImages();
            }

        } 
        catch (Exception e) {

            updateStatus("Failed to load image");
            e.printStackTrace();
        }
    }

    // -------------------- Similarity Algorithm --------------------

    public double runSimilarity(Graph<Node> g1, Graph<Node> g2) {
        return similarityService.compare(g1, g2);
    }

    // -------------------- State Access --------------------

    public Image getImage1() {
        return image1;
    }

    public Image getImage2() {
        return image2;
    }

    public void setSimilarityView(SimilarityView view) {
        this.similarityView = view;
    }

    // -------------------- Reset --------------------

    public void resetSimilarity() {
        updateStatus("Similarity reset");
    }

    // =========================================================
    // 🧩 SHARED ACCESS
    // =========================================================

    public Graph<Node> getGraph() {
        return graph;
    }

    public Image getImage() {
        return image;
    }
    
    public void runPathfindingAction() {

        if (!startSelected || !endSelected) {
            updateStatus("Please select both start and end points");
            return;
        }

        if (graph == null) {
            updateStatus("Graph not generated");
            return;
        }

        // For now, nodes are not mapped yet (coordinates only)
        runPathfinding('a', null, null);

        updateStatus("Path calculated");
    }
    
    
    public void generateSimilarityGraphs() {

        if (similarityImageFile1 == null) {
            updateStatus("Please upload Image 1 first");
            return;
        }

        if (similarityImageFile2 == null) {
            updateStatus("Please upload Image 2 first");
            return;
        }

        try {

            BufferedImage bufferedImage1 =
                    imageLoader.loadImage(similarityImageFile1.getAbsolutePath());

            BufferedImage bufferedImage2 =
                    imageLoader.loadImage(similarityImageFile2.getAbsolutePath());

            similarityGraph1 =
                    imageGraphBuilder.buildGraph(bufferedImage1);

            similarityGraph2 =
                    imageGraphBuilder.buildGraph(bufferedImage2);

            updateStatus("Similarity graphs generated successfully");
        }
        catch (Exception e) {

            similarityGraph1 = null;
            similarityGraph2 = null;

            updateStatus("Failed to generate similarity graphs: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void viewSimilarityGraphs() {

        if (similarityGraph1 == null || similarityGraph2 == null) {

            updateStatus("Please generate both graphs first");

            if (similarityView != null) {
                similarityView.renderGraphPlaceholders();
            }

            return;
        }

        if (similarityView != null) {
            similarityView.renderGraphs(similarityGraph1, similarityGraph2);
        }

        updateStatus("Similarity graphs rendered");
    }
    
    
}