package tests;

import graph.Graph;
import graph.Node;
import data_structures.CustomList;
import algorithms.pathfinding.AStar;
import algorithms.pathfinding.Dijkstra;
import tests.util.GraphVisualiser;

public class TestPathfinding {

    private static final boolean VISUAL_MODE = true;

    private static final Graph<Node> GRAPH = new Graph<>();

    private static final Node A = new Node("A");
    private static final Node B = new Node("B");
    private static final Node C = new Node("C");
    private static final Node D = new Node("D");
    private static final Node E = new Node("E");
    private static final Node F = new Node("F");
    private static final Node G = new Node("G");
    private static final Node H = new Node("H");
    private static final Node I = new Node("I");
    private static final Node J = new Node("J");
    private static final Node K = new Node("K");

    public static void main(String[] args) {

        buildGraph();

        Dijkstra<Node> dijkstra = new Dijkstra<>();
        AStar<Node> astar = new AStar<>();

       
        CustomList<Node> path = dijkstra.findPath(GRAPH, A, K);
        
        Node start = A;
        Node goal = K;

        

        PathfindingBenchmark<Node> benchmark =
                new PathfindingBenchmark<>(GRAPH, start, goal);

        benchmark.runBenchmark(
                dijkstra, "Dijkstra",
                astar, "A*",
                5,   // warm-up runs
                20   // measured runs
        );

        System.out.println("Single scenario path:");
        System.out.println(format(path));

        visual(path);
    }

    // ONE COMPLEX CONNECTED GRAPH
    private static void buildGraph() {

        GRAPH.addNode(A);
        GRAPH.addNode(B);
        GRAPH.addNode(C);
        GRAPH.addNode(D);
        GRAPH.addNode(E); 
        GRAPH.addNode(F);
        GRAPH.addNode(G);
        GRAPH.addNode(H);
        GRAPH.addNode(I);
        GRAPH.addNode(J);
        GRAPH.addNode(K);

        // Core spine (main route candidates)
        GRAPH.addEdge(A, B, 2);
        GRAPH.addEdge(B, C, 2);
        GRAPH.addEdge(C, D, 2);
        GRAPH.addEdge(D, E, 2);

        // Alternative shortcut (forces algorithm choice)
        GRAPH.addEdge(A, D, 6);

        // Mid-level branching complexity
        GRAPH.addEdge(B, E, 10);
        GRAPH.addEdge(C, E, 3);

        // Cycle region (stress traversal correctness)
        GRAPH.addEdge(E, F, 1);
        GRAPH.addEdge(F, G, 1);
        GRAPH.addEdge(G, E, 1);

        // Long  path
        GRAPH.addEdge(E, H, 5);
        GRAPH.addEdge(H, I, 5);
        GRAPH.addEdge(I, J, 5);
        GRAPH.addEdge(J, K, 5);

        // Shortcut into goal
        GRAPH.addEdge( F, K, 8);

        // Alternative competing route
        GRAPH.addEdge( C, H, 4);
    }

    // VISUAL
    private static void visual(CustomList<Node> path) {
        if (!VISUAL_MODE) return;

        try {
            GraphVisualiser.render(GRAPH, path);
        } catch (Exception e) {
            System.out.println("[VISUAL SKIPPED] " + e.getMessage());
        }
    }

    // FORMAT

    private static String format(CustomList<Node> path) {

        if (path == null || path.size() == 0) return "[]";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getId());
            if (i < path.size() - 1) sb.append(" -> ");
        }

        return sb.toString();
    }
}