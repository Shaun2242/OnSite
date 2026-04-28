package graph;

public class Graph {

    private final CustomMap adjacencyList;

    public Graph() {
        adjacencyList = new CustomMap();
    }

    // ========================
    // NODE OPERATIONS
    // ========================
    public void addNode(Node node) {
        if (adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Duplicate node: " + node.getId());
        }
        adjacencyList.put(node, new CustomList<Edge>());
    }

    public void removeNode(Node node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node does not exist");
        }

        adjacencyList.remove(node);

        // manually remove incoming edges
        CustomList<Node> nodes = adjacencyList.keySet();

        for (int i = 0; i < nodes.size(); i++) {
            Node n = nodes.get(i);

            CustomList<Edge> edges = adjacencyList.get(n);

            for (int j = 0; j < edges.size(); j++) {
                if (edges.get(j).getTarget().equals(node)) {
                    edges.removeAt(j);
                    j--;
                }
            }
        }
    }

    public CustomList<Node> getAllNodes() {
        return adjacencyList.keySet();
    }

    // ========================
    // EDGE OPERATIONS
    // ========================
    public void addEdge(Node source, Node target, double weight) {
        if (!adjacencyList.containsKey(source) || !adjacencyList.containsKey(target)) {
            throw new IllegalArgumentException("Invalid node reference");
        }

        CustomList<Edge> edges = adjacencyList.get(source);

        // Prevent duplicate edge
        for (int i = 0; i < edges.size(); i++) {
            Edge e = edges.get(i);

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

        CustomList<Edge> edges = adjacencyList.get(source);

        for (int i = 0; i < edges.size(); i++) {
            if (edges.get(i).getTarget().equals(target)) {
                edges.removeAt(i);
                i--;
            }
        }
    }

    public CustomList<Edge> getEdges(Node node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node not found");
        }
        return adjacencyList.get(node);
    }

    public CustomList<Node> getNeighbors(Node node) {
        if (!adjacencyList.containsKey(node)) {
            throw new IllegalArgumentException("Node not found");
        }

        CustomList<Node> neighbors = new CustomList<>();

        CustomList<Edge> edges = adjacencyList.get(node);

        for (int i = 0; i < edges.size(); i++) {
            neighbors.add(edges.get(i).getTarget());
        }

        return neighbors;
    }

    // ========================
    // DEBUG / TESTING
    // ========================
    public void printGraph() {
        CustomList<Node> nodes = adjacencyList.keySet();

        for (int i = 0; i < nodes.size(); i++) {
            Node node = nodes.get(i);

            System.out.print(node + " -> ");

            CustomList<Edge> edges = adjacencyList.get(node);

            for (int j = 0; j < edges.size(); j++) {
                Edge edge = edges.get(j);
                System.out.print(edge.getTarget() + "(" + edge.getWeight() + ") ");
            }

            System.out.println();
        }
    }
}