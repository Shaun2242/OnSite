package tests;

import graph.Graph;
import graph.Node;
import data_structures.CustomList;
import algorithms.pathfinding.Dijkstra;

public class TestPathfinding {

    private static int passed = 0;
    private static int total = 0;
    private static int skipped = 0;

    public static void main(String[] args) {

        testSimpleLineGraph();
        testBranchingGraph();
        testCycleGraph();
        testDisconnectedGraph();

        testDenseGraph();
        testHeavyCycleGraph();
        testEqualCostPaths();
        testStarGraph();
        testInvalidStress();

        printScore();
    }

    // =========================
    // TEST RUNNER
    // =========================

    private static void runTest(String name, CustomList<Node> expected, CustomList<Node> actual) {

        total++;

        boolean ok = comparePaths(expected, actual);

        System.out.println("\n" + name);
        System.out.println("Expected: " + format(expected));
        System.out.println("Actual  : " + format(actual));
        System.out.println("Result  : " + (ok ? "PASS" : "FAIL"));

        if (ok) passed++;
    }

    private static void runUnscoredTest(String name, CustomList<Node> actual, String expectedNote) {

        System.out.println("\n" + name);
        System.out.println("Expected: " + expectedNote);
        System.out.println("Actual  : " + format(actual));

        skipped++; // does NOT affect accuracy score
    }

    // =========================
    // COMPARISON
    // =========================

    private static boolean comparePaths(CustomList<Node> a, CustomList<Node> b) {

        if (a == null || b == null) return a == b;

        if (a.size() != b.size()) return false;

        for (int i = 0; i < a.size(); i++) {
            if (!a.get(i).getId().equals(b.get(i).getId())) {
                return false;
            }
        }

        return true;
    }

    private static String format(CustomList<Node> path) {

        if (path == null || path.size() == 0) return "[]";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).getId());

            if (i < path.size() - 1) sb.append(" -> ");
        }

        return sb.toString();
    }

    // =========================
    // SCORE
    // =========================

    private static void printScore() {

        int evaluated = passed + (total - passed);

        double accuracy = (total == 0) ? 0 : ((double) passed / total) * 100;

        System.out.println("\n=======================");
        System.out.println("DIJKSTRA STRESS REPORT");
        System.out.println("=======================");
        System.out.println("Passed  : " + passed);
        System.out.println("Failed  : " + (total - passed));
        System.out.println("Skipped : " + skipped);
        System.out.println("Total evaluated: " + total);
        System.out.println("Accuracy : " + String.format("%.2f", accuracy) + "%");
    }

    // =========================
    // BASIC TESTS
    // =========================

    private static void testSimpleLineGraph() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");

        graph.addNode(A); graph.addNode(B); graph.addNode(C);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, C, 1);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> expected = new CustomList<>();
        expected.add(A); expected.add(B); expected.add(C);

        CustomList<Node> actual = dijkstra.findPath(graph, A, C);

        runTest("TEST 1: Simple Line", expected, actual);
    }

    private static void testBranchingGraph() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");
        Node D = new Node("D");

        graph.addNode(A); graph.addNode(B);
        graph.addNode(C); graph.addNode(D);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, D, 10);
        graph.addEdge(A, C, 2);
        graph.addEdge(C, D, 1);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> expected = new CustomList<>();
        expected.add(A); expected.add(C); expected.add(D);

        CustomList<Node> actual = dijkstra.findPath(graph, A, D);

        runTest("TEST 2: Branching Graph", expected, actual);
    }

    private static void testCycleGraph() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");

        graph.addNode(A); graph.addNode(B); graph.addNode(C);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, C, 1);
        graph.addEdge(C, A, 1);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> expected = new CustomList<>();
        expected.add(A); expected.add(B); expected.add(C);

        CustomList<Node> actual = dijkstra.findPath(graph, A, C);

        runTest("TEST 3: Cycle Graph", expected, actual);
    }

    private static void testDisconnectedGraph() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");

        graph.addNode(A); graph.addNode(B); graph.addNode(C);

        graph.addEdge(A, B, 1);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> expected = new CustomList<>();

        CustomList<Node> actual = dijkstra.findPath(graph, A, C);

        runTest("TEST 4: Disconnected Graph", expected, actual);
    }

    // =========================
    // STRESS TESTS
    // =========================

    private static void testDenseGraph() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");
        Node D = new Node("D");
        Node E = new Node("E");

        graph.addNode(A); graph.addNode(B);
        graph.addNode(C); graph.addNode(D);
        graph.addNode(E);

        graph.addEdge(A, B, 2);
        graph.addEdge(B, E, 10);

        graph.addEdge(A, C, 1);
        graph.addEdge(C, D, 1);
        graph.addEdge(D, E, 1);

        graph.addEdge(A, E, 50);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> expected = new CustomList<>();
        expected.add(A); expected.add(C); expected.add(D); expected.add(E);

        CustomList<Node> actual = dijkstra.findPath(graph, A, E);

        runTest("TEST 5: Dense Graph", expected, actual);
    }

    private static void testHeavyCycleGraph() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");
        Node D = new Node("D");

        graph.addNode(A); graph.addNode(B);
        graph.addNode(C); graph.addNode(D);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, C, 1);
        graph.addEdge(C, D, 1);

        graph.addEdge(B, A, 10);
        graph.addEdge(C, A, 50);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> expected = new CustomList<>();
        expected.add(A); expected.add(B); expected.add(C); expected.add(D);

        CustomList<Node> actual = dijkstra.findPath(graph, A, D);

        runTest("TEST 6: Cycle Stress", expected, actual);
    }

    private static void testEqualCostPaths() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");
        Node D = new Node("D");

        graph.addNode(A); graph.addNode(B);
        graph.addNode(C); graph.addNode(D);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, D, 2);

        graph.addEdge(A, C, 1);
        graph.addEdge(C, D, 2);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> actual = dijkstra.findPath(graph, A, D);

        runUnscoredTest(
            "TEST 7: Equal Cost Paths",
            actual,
            "A -> B -> D OR A -> C -> D (both valid)"
        );
    }

    private static void testStarGraph() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");
        Node D = new Node("D");
        Node E = new Node("E");

        graph.addNode(A); graph.addNode(B);
        graph.addNode(C); graph.addNode(D);
        graph.addNode(E);

        graph.addEdge(A, B, 5);
        graph.addEdge(A, C, 1);
        graph.addEdge(A, D, 1);
        graph.addEdge(A, E, 10);

        graph.addEdge(C, E, 1);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        CustomList<Node> expected = new CustomList<>();
        expected.add(A); expected.add(C); expected.add(E);

        CustomList<Node> actual = dijkstra.findPath(graph, A, E);

        runTest("TEST 8: Star Graph", expected, actual);
    }

    private static void testInvalidStress() {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");

        graph.addNode(A); graph.addNode(B);

        graph.addEdge(A, B, -5);

        Dijkstra<Node> dijkstra = new Dijkstra<>();

        try {
            CustomList<Node> actual = dijkstra.findPath(graph, A, B);

            runUnscoredTest(
                "TEST 9: Negative Weight Stress",
                actual,
                "Invalid input (Dijkstra not defined for negative weights)"
            );

        } catch (Exception e) {
            System.out.println("\nTEST 9: Negative Weight Stress");
            System.out.println("Caught expected failure: " + e.getMessage());
        }
    }
}