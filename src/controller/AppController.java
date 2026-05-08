package controller;

import java.io.File;
import java.awt.image.BufferedImage;

import javafx.concurrent.Task;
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

/**
 * Core application controller responsible for managing:
 * - Navigation between views
 * - Pathfinding workflow
 * - Image similarity workflow
 * - Graph generation from images
 *
 * Acts as the central bridge between UI and backend services.
 */
public class AppController {

	private MainWindow mainWindow;

	private File loadedImage;
	private File similarityImageFile1;
	private File similarityImageFile2;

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

  

    /**
     * Initializes controller services and graph structure.
     */
    public AppController() {
        this.pathService = new PathfindingService<>();
        this.similarityService = new SimilarityService<>();
        this.imageLoader = new ImageLoader();
        this.imageGraphBuilder = new ImageGraphBuilder();
        this.graph = new Graph<>();
    }

    /**
     * Sets the main application window reference.
     *
     * @param mainWindow primary UI container
     */
    public void setMainWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
    }

    /**
     * Updates the status bar and console output.
     *
     * @param message status message to display
     */
    private void updateStatus(String message) {
        if (mainWindow != null) {
            mainWindow.updateStatus(message);
        }
        System.out.println(message);
    }

    /**
     * Navigates to the home view.
     */
    public void showHome() {
        if (mainWindow == null) return;

        mainWindow.clearViews();

        HomeView homeView = new HomeView(this);
        mainWindow.setCenterView(homeView.getView());

        mainWindow.updateBreadcrumb("Home");
        mainWindow.updateStatus("Home");
    }

    /**
     * Navigates to the pathfinding view.
     */
    public void showPathfinding() {
        if (mainWindow == null) return;

        mainWindow.clearViews();

        pathFindingView = new PathfindingView(this);
        mainWindow.setCenterView(pathFindingView.getView());

        mainWindow.updateBreadcrumb("Home", "Pathfinding");
        mainWindow.updateStatus("Pathfinding Mode");
    }

    /**
     * Navigates to the similarity view.
     */
    public void showSimilarity() {
        if (mainWindow == null) return;

        mainWindow.clearViews();

        similarityView = new SimilarityView(this);
        mainWindow.setCenterView(similarityView.getView());

        mainWindow.updateBreadcrumb("Home", "Similarity");
        mainWindow.updateStatus("Similarity Mode");
    }

    /**
     * Uploads an image for pathfinding and resets previous graph.
     *
     * @param file selected image file
     */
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

    /**
     * Placeholder upload method (future file chooser integration).
     */
    public void uploadImage() {
        updateStatus("Upload triggered (waiting for file chooser)");
    }

    /**
     * Generates graph from loaded image.
     */
    @SuppressWarnings("unused")
	public void generateGraph() {

        if (loadedImage == null) {
            updateStatus("Please upload an image before generating a graph");
            return;
        }

        if (pathFindingView != null) {
            pathFindingView.showLoader("Generating navigation graph...");
        }

        Task<Graph<Node>> graphTask = new Task<>() {

            @Override
            protected Graph<Node> call() throws Exception {

                BufferedImage bufferedImage =
                        imageLoader.loadImage(loadedImage.getAbsolutePath());

                return imageGraphBuilder.buildGraph(bufferedImage);
            }
        };

        graphTask.setOnSucceeded(event -> {

            graph = graphTask.getValue();

            updateStatus("Graph generated successfully from image");

            if (pathFindingView != null) {
                pathFindingView.hideLoader();
            }
        });

        graphTask.setOnFailed(event -> {

            graph = null;

            Throwable error = graphTask.getException();

            updateStatus("Failed to generate graph: " + error.getMessage());

            error.printStackTrace();

            if (pathFindingView != null) {
                pathFindingView.hideLoader();
            }
        });

        Thread thread = new Thread(graphTask);

        thread.setDaemon(true);
        thread.start();
    }
  

    /**
     * Displays generated graph on UI.
     */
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

        if (pathFindingView != null) {
            pathFindingView.renderGraph(graph);
        }

        updateStatus("Graph ready for rendering");
    }

    /**
     * Enables selection of start point on canvas.
     */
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

    /**
     * Enables selection of end point on canvas.
     */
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

    /**
     * Handles canvas click events for start/end selection.
     *
     * @param x clicked x coordinate
     * @param y clicked y coordinate
     */
    public void handleCanvasClick(double x, double y) {

        switch (currentMode) {

            case START:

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

            case END:

                if (!startSelected) {
                    updateStatus("Select start point first");
                    currentMode = Mode.NONE;
                    return;
                }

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

            default:
                updateStatus("Select Start or End mode first");
                break;
        }
    }

    /**
     * Runs pathfinding algorithm between two nodes.
     *
     * @param type algorithm type
     * @param start start node
     * @param end end node
     * @return computed path
     */
    public CustomList<Node> runPathfinding(char type, Node start, Node end) {
        return pathService.find(type, graph, start, end);
    }

    /**
     * Resets all pathfinding state.
     */
    public void resetPathfinding() {

        currentMode = Mode.NONE;

        startSelected = false;
        endSelected = false;

        startX = 0;
        startY = 0;

        endX = 0;
        endY = 0;

        graph = null;

        image = null;
        loadedImage = null;

        if (pathFindingView != null) {
            pathFindingView.resetCanvas();
        }

        updateStatus("Pathfinding reset completed");
    }

    /**
     * Uploads image for similarity comparison.
     *
     * @param index image slot (1 or 2)
     * @param file selected file
     */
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
            } else if (index == 2) {

                similarityImageFile2 = file;
                image2 = image;

                updateStatus("Image 2 loaded: " + file.getName());
            } else {

                updateStatus("Invalid image index");
                return;
            }

            if (similarityView != null) {
                similarityView.renderImages();
            }

        } catch (Exception e) {

            updateStatus("Failed to load image");
            e.printStackTrace();
        }
    }

    /**
     * Runs similarity comparison between two graphs.
     *
     * @param g1 first graph
     * @param g2 second graph
     * @return similarity score
     */
    public double runSimilarity(Graph<Node> g1, Graph<Node> g2) {
        return similarityService.compare(g1, g2);
    }

    /**
     * Gets first similarity image.
     *
     * @return image 1
     */
    public Image getImage1() {
        return image1;
    }

    /**
     * Gets second similarity image.
     *
     * @return image 2
     */
    public Image getImage2() {
        return image2;
    }

    /**
     * Sets active similarity view reference.
     *
     * @param view similarity view
     */
    public void setSimilarityView(SimilarityView view) {
        this.similarityView = view;
    }

    /**
     * Resets similarity workspace.
     */
    public void resetSimilarity() {

        image1 = null;
        image2 = null;

        similarityImageFile1 = null;
        similarityImageFile2 = null;

        similarityGraph1 = null;
        similarityGraph2 = null;

        if (similarityView != null) {
            similarityView.resetView();
        }

        updateStatus("Similarity reset completed");
    }

    /**
     * Gets main graph.
     *
     * @return graph
     */
    public Graph<Node> getGraph() {
        return graph;
    }

    /**
     * Gets loaded image.
     *
     * @return image
     */
    public Image getImage() {
        return image;
    }

    /**
     * Executes full pathfinding workflow.
     */
    @SuppressWarnings("unused")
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

        if (pathFindingView != null) {
            pathFindingView.showLoader("Calculating optimal route...");
        }

        Task<CustomList<Node>> pathTask = new Task<>() {

            @Override
            protected CustomList<Node> call() throws Exception {

                return runPathfinding('A', startNode, endNode);
            }
        };

        pathTask.setOnSucceeded(event -> {

            CustomList<Node> path = pathTask.getValue();

            if (path == null || path.size() == 0) {

                updateStatus("No valid path found between selected points");

                if (pathFindingView != null) {
                    pathFindingView.drawPath(path);
                }

            } else {

                if (pathFindingView != null) {
                    pathFindingView.drawPath(path);
                }

                updateStatus(
                    "Path calculated successfully (" + path.size() + " nodes)"
                );
            }

            if (pathFindingView != null) {
                pathFindingView.hideLoader();
            }
        });

        pathTask.setOnFailed(event -> {

            Throwable error = pathTask.getException();

            updateStatus("Pathfinding failed: " + error.getMessage());

            error.printStackTrace();

            if (pathFindingView != null) {
                pathFindingView.hideLoader();
            }
        });

        Thread thread = new Thread(pathTask);

        thread.setDaemon(true);
        thread.start();
    }
  

    /**
     * Generates similarity graphs for both images.
     */
    public void generateSimilarityGraphs() {

        if (similarityImageFile1 == null) {
            updateStatus("Please upload Image 1 first");
            return;
        }

        if (similarityImageFile2 == null) {
            updateStatus("Please upload Image 2 first");
            return;
        }

        if (similarityView != null) {
            javafx.application.Platform.runLater(() ->
                similarityView.showLoader("Generating similarity graphs...")
            );
        }

        Task<Void> task = new Task<>() {

            @Override
            protected Void call() throws Exception {

                BufferedImage bufferedImage1 =
                        imageLoader.loadImage(similarityImageFile1.getAbsolutePath());

                BufferedImage bufferedImage2 =
                        imageLoader.loadImage(similarityImageFile2.getAbsolutePath());

                similarityGraph1 =
                        imageGraphBuilder.buildGraph(bufferedImage1);

                similarityGraph2 =
                        imageGraphBuilder.buildGraph(bufferedImage2);

                return null;
            }

            @Override
            protected void succeeded() {

                updateStatus("Similarity graphs generated successfully");

                if (similarityView != null) {                    
                    similarityView.hideLoader();
                }
            }

            @Override
            protected void failed() {

                Throwable error = getException();

                similarityGraph1 = null;
                similarityGraph2 = null;

                updateStatus("Failed to generate similarity graphs: " + error.getMessage());

                error.printStackTrace();

                if (similarityView != null) {
                    similarityView.hideLoader();
                }
            }
        };

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }
    
   

    /**
     * Displays similarity graphs.
     */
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

    /**
     * Executes similarity calculation.
     */
    public void runSimilarityAction() {

        if (similarityGraph1 == null || similarityGraph2 == null) {
            updateStatus("Generate both similarity graphs first");
            return;
        }

        if (similarityView != null) {
            javafx.application.Platform.runLater(() ->
                similarityView.showLoader("Calculating similarity score...")
            );
        }

        Task<Double> similarityTask = new Task<>() {

            @Override
            protected Double call() throws Exception {
                return runSimilarity(similarityGraph1, similarityGraph2);
            }

            @Override
            protected void succeeded() {

                double similarity = getValue();
                double percentage = similarity * 100;

                String message;

                if (percentage >= 95) {
                    message = "Similarity score: " + String.format("%.2f%%", percentage)
                            + " - Minimal Environmental change";
                } 
                else if (percentage >= 80) {
                    message = "Similarity score: " + String.format("%.2f%%", percentage)
                            + " - Moderate changes";
                } 
                else if (percentage >= 60) {
                    message = "Similarity score: " + String.format("%.2f%%", percentage)
                            + " - Significant Environmental changes detected";
                } 
                else {
                    message = "Similarity score: " + String.format("%.2f%%", percentage)
                            + " - Severe environmental disruption";
                }

                updateStatus(message);

                if (similarityView != null) {
                    similarityView.hideLoader();
                }
            }

            @Override
            protected void failed() {

                Throwable error = getException();

                updateStatus("Similarity calculation failed: " + error.getMessage());

                error.printStackTrace();

                if (similarityView != null) {
                    similarityView.hideLoader();
                }
            }
        };

        Thread thread = new Thread(similarityTask);
        thread.setDaemon(true);
        thread.start();
    }

 

    /**
     * Finds nearest graph node to canvas click.
     *
     * @param canvasX x coordinate
     * @param canvasY y coordinate
     * @return closest node
     */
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