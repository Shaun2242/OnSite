package graph;

import java.util.*;

public class Graph {

    private final Map<Node, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    // ========================
    // NODE OPERATIONS
    // ========================
    public void addNode(Node node) {
        if (adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Duplicate node: " + node.getId());
        }
        adjacencyList.put(node, new ArrayList<>());
    }

    public void removeNode(Node node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node does not exist");
        }

        adjacencyList.remove(node);

        // Remove edges pointing TO this node
        for (List<Edge> edges : adjacencyList.values()) {
            edges.removeIf(edge -> edge.getTarget().equals(node));
        }
    }

    public Set<Node> getAllNodes() {
        return adjacencyList.keySet(); 
    }

    // ========================
    // EDGE OPERATIONS
    // ========================
    public void addEdge(Node source, Node target, double weight) {
        if (!adjacencyList.containsKey(source) || !adjacencyList.containsKey(target)) {
            throw new IllegalArgumentException("Invalid node reference");
        }

        List<Edge> edges = adjacencyList.get(source);

        // Prevent duplicate edge
        for (Edge e : edges) {
            if (e.getTarget().equals(target)) {
                throw new IllegalArgumentException("Duplicate edge");
            }
        }

        edges.add(new Edge(source, target, weight));
    }

    public void removeEdge(Node source, Node target) {
        if (!adjacencyList.containsKey(source)) {
            throw new IllegalArgumentException("Source node not found");
        }

        List<Edge> edges = adjacencyList.get(source);
        edges.removeIf(e -> e.getTarget().equals(target));
    }
    
    public List<Edge> getEdges(Node node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node not found");
        }
        return adjacencyList.get(node);
    }
    
    public List<Node> getNeighbors(Node node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node not found");
        }

        List<Node> neighbors = new ArrayList<>();
        for (Edge edge : adjacencyList.get(node)) {
            neighbors.add(edge.getTarget());
        }
        return neighbors;
    }

    // ========================
    // DEBUG / TESTING
    // ========================
    public void printGraph() {
        for (Node node : adjacencyList.keySet()) {
            System.out.print(node + " -> ");
            for (Edge edge : adjacencyList.get(node)) {
                System.out.print(edge.getTarget() + "(" + edge.getWeight() + ") ");
            }
            System.out.println();
        }
    }
}