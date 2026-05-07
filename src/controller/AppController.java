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

        if (loadedImage == null) {
            updateStatus("Please upload an image before selecting start point");
            return;
        }
    	
        if (startSelected) {
            updateStatus("Start point already selected");
            return;
        }

        currentMode = Mode.START;
        updateStatus("Click on canvas to set START point");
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
        updateStatus("Click on canvas to set END point");
    }

    // -------------------- Canvas Click Handling --------------------

    public void handleCanvasClick(double x, double y) {
    	 System.out.println("CLICK RECEIVED: " + x + "," + y);
        switch (currentMode) {

            // =========================
            // START POINT SELECTION
            // =========================
            case START:

                // already locked → ignore further clicks
                if (startSelected) {
                    updateStatus("Start point already selected");
                    currentMode = Mode.NONE;
                    return;
                }

                startX = x;
                startY = y;
                startSelected = true;

                updateStatus("Start point set at (" + x + ", " + y + ")");

                if (pathFindingView != null) {
                    pathFindingView.drawStartPoint(x, y);
                }

                currentMode = Mode.NONE;
                break;

            // =========================
            // END POINT SELECTION
            // =========================
            case END:

                // must have start first
                if (!startSelected) {
                    updateStatus("Select start point first");
                    currentMode = Mode.NONE;
                    return;
                }

                // already locked → ignore further clicks
                if (endSelected) {
                    updateStatus("End point already selected");
                    currentMode = Mode.NONE;
                    return;
                }

                endX = x;
                endY = y;
                endSelected = true;

                updateStatus("End point set at (" + x + ", " + y + ")");

                if (pathFindingView != null) {
                    pathFindingView.drawEndPoint(x, y);
                }

                currentMode = Mode.NONE;
                break;

            // =========================
            // DEFAULT (NO ACTIVE MODE)
            // =========================
            default:
                updateStatus("Select Start or End mode first");
                break;
        }
    }

    // -------------------- Pathfinding Algorithm --------------------

    public CustomList<Node> runPathfinding(char type, Node start, Node end) {
        return pathService.find(type, graph, start, end);
    }

    // -------------------- Reset --------------------

    public void resetPathfinding() {

        // =========================
        // RESET STATE FLAGS
        // =========================
        currentMode = Mode.NONE;

        startSelected = false;
        endSelected = false;

        // =========================
        // RESET COORDINATES
        // =========================
        startX = 0;
        startY = 0;

        endX = 0;
        endY = 0;

        // =========================
        // RESET GRAPH + IMAGE STATE
        // =========================
        graph = null;
        image = null;
        loadedImage = null;

        // =========================
        // RESET VIEW (VISUAL ONLY)
        // =========================
        if (pathFindingView != null) {
            pathFindingView.resetCanvas();
        }

        updateStatus("Pathfinding reset completed");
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

        if (!startSelected) {
            updateStatus("Start point not selected");
            return;
        }

        if (!endSelected) {
            updateStatus("End point not selected");
            return;
        }

        if (graph == null) {
            updateStatus("Graph not generated");
            return;
        }

        Node startNode = findClosestNodeForCanvasPoint(startX, startY);
        Node endNode = findClosestNodeForCanvasPoint(endX, endY);

        if (startNode == null || endNode == null) {
            updateStatus("Could not map selected points to graph nodes");
            return;
        }

        CustomList<Node> path = runPathfinding('A', startNode, endNode);

        if (path == null || path.size() == 0) {
            updateStatus("No valid path found between selected points");
            if (pathFindingView != null) {
                pathFindingView.drawPath(path);
            }
            return;
        }

        if (pathFindingView != null) {
            pathFindingView.drawPath(path);
        }

        updateStatus("Path calculated successfully (" + path.size() + " nodes)");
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

    public void runSimilarityAction() {

        if (similarityGraph1 == null || similarityGraph2 == null) {
            updateStatus("Generate both similarity graphs first");
            return;
        }

        double similarity = runSimilarity(similarityGraph1, similarityGraph2);
        updateStatus(String.format("Similarity score: %.3f", similarity));
    }

    private Node findClosestNodeForCanvasPoint(double canvasX, double canvasY) {
        if (graph == null || image == null) {
            return null;
        }

        double canvasWidth = 700.0;
        double canvasHeight = 500.0;
        double imageWidth = image.getWidth();
        double imageHeight = image.getHeight();

        if (imageWidth <= 0 || imageHeight <= 0) {
            return null;
        }

        double scale = Math.min(canvasWidth / imageWidth, canvasHeight / imageHeight);
        double drawnWidth = imageWidth * scale;
        double drawnHeight = imageHeight * scale;
        double offsetX = (canvasWidth - drawnWidth) / 2.0;
        double offsetY = (canvasHeight - drawnHeight) / 2.0;

        double imageX = (canvasX - offsetX) / scale;
        double imageY = (canvasY - offsetY) / scale;

        if (imageX < 0 || imageY < 0 || imageX > imageWidth || imageY > imageHeight) {
            return null;
        }

        CustomList<Node> nodes = graph.getAllNodes();
        Node best = null;
        double bestDistance = Double.MAX_VALUE;

        for (int i = 0; i < nodes.size(); i++) {
            Node node = nodes.get(i);
            double dx = node.getX() - imageX;
            double dy = node.getY() - imageY;
            double distSq = dx * dx + dy * dy;
            if (distSq < bestDistance) {
                bestDistance = distSq;
                best = node;
            }
        }

        return best;
    }
    
    
}