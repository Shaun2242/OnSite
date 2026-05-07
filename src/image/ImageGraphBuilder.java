Lpackage image;

import java.awt.image.BufferedImage;

import data_structures.CustomList;
import graph.Graph;
import graph.Node;

/**
 * this lass builds a graph representation of an image by treating traversable( sumtin  walkable)  pixels as nodes
 * and connecting adjacent traversable pixels 
 *
 * Pixels are considered "traversable" if their intensity exceeds a configurable threshold
 * (i.e., bright/light pixels form the walkable graph). Edge weights factor in both the
 * Euclidean distance between pixels and their average brightness, so darker paths cost more.
 *
 * Large images are automatically downsampled to keep the graph within a manageable size.
 */
public class ImageGraphBuilder {

    /** Maximum dimension (width or height) of the sampled graph in nodes. */
    private static final int MAX_GRAPH_DIMENSION = 220;

    /** Extracts color/intensity features from raw RGB pixel values. */
    private final ImageFeatureExtractor featureExtractor;

    /**
     * Intensity threshold btwn 0-255 used to decide if a pixel is traversable.
     * Pixels with intensity above this value are included as graph nodes.
     */
    private double intensityThreshold;

    /**
     * Radius  within which neighboring nodes are connected by edges.
     * i  will set iy to a radius of 1 which connects each node to its immediate 8 neighbors 
     */
    private int adjacencyRadius;

    public ImageGraphBuilder() {
        this.featureExtractor = new ImageFeatureExtractor();
        this.intensityThreshold = 128.0; // 128 since its gray so less than this is non transversable greater is 
        this.adjacencyRadius = 1;
    }



    /**
     * Converts a buffered i mage into a graph  of traversable pixels.
     *
     * what ill need to ensure the builf function does 
     *  Calculate a sampling step so the graph stays within MAX_GRAPH_DIMENSION on each axis.
     *  Sample the image at regular intervals, creating a Node for each traversable pixel.
     *  Connect each node to its neighbors within adjacencyRadius with weighted edges.
     *
     * @param image the source image to convert; must not be null
     * @return a graph where nodes are traversable pixels and edges represent adjacency
     * @throws IllegalArgumentException if image is null
     */
    public Graph<Node> buildGraph(BufferedImage image) {
        if (image == null) {
            throw new IllegalArgumentException("Image cannot be null");
        }

        Graph<Node> graph = new Graph<>();
        int width = image.getWidth();
        int height = image.getHeight();

        // Determine how many original pixels each sampled step represents
        int samplingStep = calculateSamplingStep(width, height);

        // Dimensions of the downsampled grid and det how many sampled nodes fit across the image
        int sampledWidth = (width + samplingStep - 1) / samplingStep;
        int sampledHeight = (height + samplingStep - 1) / samplingStep;

        // 2D grid to track which sampled positions have nodes (null = non-traversable or skipped)
        Node[][] nodeGrid = new Node[sampledWidth][sampledHeight];

        //  Create nodes for all traversable sampled pixels 
        for (int sx = 0; sx < sampledWidth; sx++) {
            for (int sy = 0; sy < sampledHeight; sy++) {
                // Map sampled grid coordinates back to original image coordinates
                int x = sx * samplingStep;
                int y = sy * samplingStep;

                int rgb = image.getRGB(x, y);

                // Only add a node if this pixel is bright enough to be traversable
                if (featureExtractor.isTraversable(rgb, intensityThreshold)) {
                    Node node = new Node(generateNodeId(x, y), x, y);
                    nodeGrid[sx][sy] = node;
                    graph.addNode(node);
                }
            }
        }

        // Connect adjacent traversable nodes with weighted edges 
        for (int sx = 0; sx < sampledWidth; sx++) {
            for (int sy = 0; sy < sampledHeight; sy++) {
                if (nodeGrid[sx][sy] != null) {
                    createEdgesForNode(graph, nodeGrid, sx, sy, sampledWidth, sampledHeight, image);
                }
            }
        }

        return graph;
    }

    /**
     * Calculates how many original image pixels each sampled step should span,
     * ensuring neither axis of the resulting graph exceeds MAX_GRAPH_DIMENSION nodes.
     *The sampling step is essentially a "skip every N pixels"  that downsamples the image so the graph doesn't get enormous. SO the graph gets built quickeer
     *If you have a 2200×1800 image and made every pixel a node, you'd have ~4 million nodes. That's way too many to run graph algorithms on efficiently
     *
     * @param width  original image width in pixels
     * @param height original image height in pixels
     * @return the number of pixels to skip between sampled positions min in our caze is 1
     */
    private int calculateSamplingStep(int width, int height) {
        int longestSide = Math.max(width, height);
        return Math.max(1, (int) Math.ceil((double) longestSide / MAX_GRAPH_DIMENSION));
    }

    /**
     * Creates edges between a given node and all of its traversable neighbors
     * within the  adjacency radius of 1 . Skips pairs that already share an edge to avoid duplicates.
     *
     * @param graph     the graph being built
     * @param nodeGrid  2D array of nodes indexed by sampled grid coordinates
     * @param sx        sampled x-index of the current node
     * @param sy        sampled y-index of the current node
     * @param width     total sampled grid width
     * @param height    total sampled grid height
     * @param image     the original image, used for pixel intensity lookups
     */
    private void createEdgesForNode(Graph<Node> graph, Node[][] nodeGrid,
                                    int sx, int sy, int width, int height, BufferedImage image) {
        Node currentNode = nodeGrid[sx][sy];

        // Iterate over all sampled positions within the adjacency radius
        for (int dx = -adjacencyRadius; dx <= adjacencyRadius; dx++) {
            for (int dy = -adjacencyRadius; dy <= adjacencyRadius; dy++) {
                // Skip the node itself
                if (dx == 0 && dy == 0) {
                    continue;
                }

                int neighborX = sx + dx;
                int neighborY = sy + dy;

                // Only connect if the neighbor is within bounds and is a traversable node
                if (isValidPosition(neighborX, neighborY, width, height)
                        && nodeGrid[neighborX][neighborY] != null) {

                    Node neighborNode = nodeGrid[neighborX][neighborY];

                    // Avoid duplicate edge in the same direction.
                    if (!edgeExists(graph, currentNode, neighborNode)) {
                        double weight = calculateEdgeWeight(currentNode, neighborNode, image);
                        graph.addEdge(currentNode, neighborNode, weight);
                    }

                    // Ensure reverse direction exists so pathfinding can move both ways.
                    if (!edgeExists(graph, neighborNode, currentNode)) {
                        double weight = calculateEdgeWeight(neighborNode, currentNode, image);
                        graph.addEdge(neighborNode, currentNode, weight);
                    }
                }
            }
        }
    }

    /**
     * Returns true if the given (x, y) position falls within the sampled grid bounds.
     *
     * @param x      sampled x-coordinate to check
     * @param y      sampled y-coordinate to check
     * @param width  total sampled grid width
     * @param height total sampled grid height
     * @return true if the position is valid; false otherwise
     */
    private boolean isValidPosition(int x, int y, int width, int height) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    /**
     * Checks whether a directed edge already exists from source to target in the graph.
     * we will Use ts  methhod to prevent adding duplicate undirected edges when iterating neighbors.
     *
     * @param graph  the graph to query
     * @param source the source node
     * @param target the node to check for in source's neighbor list
     * @return true if the edge already exists; false otherwise
     */
    private boolean edgeExists(Graph<Node> graph, Node source, Node target) {
        try {
            CustomList<Node> neighbors = graph.getNeighbors(source);
            return neighbors.contains(target);
        } catch (IllegalArgumentException e) {
           
            return false;
        }
    }

    /**
     * Calculates the weight of an edge between two adjacent nodes.
     *
     * wiegth formula : weight = Euclidean distance × (2.0 − average normalized intensity)
     *
     * This means:
     * - Longer edges have  a longer distance 
     * - Darker pixel pairs cost more, since their average intensity is lower,
     *   pushing the multiplier closer to 2.0. Bright pairs get a multiplier near 1.0.
     *
     * @param source the first node
     * @param target the second node
     * @param image  the source image used to look up pixel intensities
     * @return the computed edge weight (always positive)
     */
    private double calculateEdgeWeight(Node source, Node target, BufferedImage image) {
        double distance = calculateEuclideanDistance(source, target);

        int sourceRgb = image.getRGB((int) source.getX(), (int) source.getY());
        int targetRgb = image.getRGB((int) target.getX(), (int) target.getY());

        // Normalized intensities are in the range [0.0, 1.0]
        double sourceIntensity = featureExtractor.getNormalizedIntensity(sourceRgb);
        double targetIntensity = featureExtractor.getNormalizedIntensity(targetRgb);
        double avgIntensity = (sourceIntensity + targetIntensity) / 2.0;

        // Brighter avg intensity → multiplier closer to 1.0 (cheaper edge)
        // Darker avg intensity  → multiplier closer to 2.0 (costlier edge)
        return distance * (2.0 - avgIntensity);
    }

    /**
     * Computes the straight-line (Euclidean) distance between two nodes
     * based on their original image pixel coordinates.
     *
     * @param node1 the first node
     * @param node2 the second node
     * @return the Euclidean distance between the two nodes' positions
     */
    private double calculateEuclideanDistance(Node node1, Node node2) {
        double dx = node1.getX() - node2.getX();
        double dy = node1.getY() - node2.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Generates a unique string identifier for a node based on its pixel coordinates.
     *
     * @param x the x-coordinate of the pixel in the original image
     * @param y the y-coordinate of the pixel in the original image
     * @return a string in the format "node_x_y"
     */
    private String generateNodeId(int x, int y) {
        return "node_" + x + "_" + y;
    }

}