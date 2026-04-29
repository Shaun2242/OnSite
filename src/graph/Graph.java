package graph;

import data_structures.CustomList;
import data_structures.CustomMap;

public class Graph <T extends Node> {

    private final CustomMap<T, CustomList<Edge<T>>> adjacencyList;

    public Graph() {
        adjacencyList = new CustomMap<>();
    }

    // ========================
    // NODE OPERATIONS
    // ========================

    public void addNode(T node) {
        if (adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Duplicate node: " + node.getId());
        }
        adjacencyList.put(node, new CustomList<Edge<T>>());
    }

    public void removeNode(T node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node does not exist");
        }

        adjacencyList.remove(node);

        CustomList<T> nodes = adjacencyList.keySet();

        for (int i = 0; i < nodes.size(); i++) {
            T n = nodes.get(i);

            CustomList<Edge<T>> edges = adjacencyList.get(n);

            for (int j = 0; j < edges.size(); j++) {
                if (edges.get(j).getTarget().equals(node)) {
                    edges.removeAt(j);
                    j--;
                }
            }
        }
    }

    public CustomList<T> getAllNodes() {
        return adjacencyList.keySet();
    }

    // ========================
    // EDGE OPERATIONS
    // ========================

    public void addEdge(T source, T target, double weight) {
        if (!adjacencyList.containsKey(source) || !adjacencyList.containsKey(target)) {
            throw new IllegalArgumentException("Invalid node reference");
        }

        CustomList<Edge<T>> edges = adjacencyList.get(source);

        for (int i = 0; i < edges.size(); i++) {
            Edge<T> e = edges.get(i);

            if (e.getTarget().equals(target)) {
                throw new IllegalArgumentException("Duplicate edge");
            }
        }

        edges.add(new Edge<>(source, target, weight));
    }

    public void removeEdge(T source, T target) {
        if (!adjacencyList.containsKey(source)) {
            throw new IllegalArgumentException("Source node not found");
        }

        CustomList<Edge<T>> edges = adjacencyList.get(source);

        for (int i = 0; i < edges.size(); i++) {
            if (edges.get(i).getTarget().equals(target)) {
                edges.removeAt(i);
                i--;
            }
        }
    }

    public CustomList<Edge<T>> getEdges(T node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node not found");
        }
        return adjacencyList.get(node);
    }

    public CustomList<T> getNeighbors(T node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node not found");
        }

        CustomList<T> neighbors = new CustomList<>();
        CustomList<Edge<T>> edges = adjacencyList.get(node);

        for (int i = 0; i < edges.size(); i++) {
            neighbors.add(edges.get(i).getTarget());
        }

        return neighbors;
    }

    // ========================
    // DEBUG
    // ========================

    public void printGraph() {
        CustomList<T> nodes = adjacencyList.keySet();

        for (int i = 0; i < nodes.size(); i++) {
            T node = nodes.get(i);

            System.out.print(node + " -> ");

            CustomList<Edge<T>> edges = adjacencyList.get(node);

            for (int j = 0; j < edges.size(); j++) {
                Edge<T> edge = edges.get(j);
                System.out.print(edge.getTarget() + "(" + edge.getWeight() + ") ");
            }

            System.out.println();
        }
    }
}