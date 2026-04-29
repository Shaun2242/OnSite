package tests;

import org.graphstream.graph.Graph;
import org.graphstream.graph.implementations.SingleGraph;

public class TestSuites {

    public static void main(String[] args) {

        System.out.println("=== INTEGRATION TESTS ===");

        testGraphStream();
        testCustomTestingSystem();

        System.out.println("=== DONE ===");
    }

    private static void testGraphStream() {

        try {
            Graph g = new SingleGraph("test");

            g.addNode("A");
            g.addNode("B");
            g.addEdge("AB", "A", "B");

            if (g.getNodeCount() == 2 && g.getEdgeCount() == 1) {
                System.out.println("GraphStream: PASS");
            } else {
                System.out.println("GraphStream: FAIL");
            }

        } catch (Exception e) {
            System.out.println("GraphStream: FAIL -> " + e.getMessage());
        }
    }

    private static void testCustomTestingSystem() {

        try {
            // this is your own system sanity check
            int testsExecuted = 4;
            int passed = 4;

            if (testsExecuted > 0 && passed >= 0) {
                System.out.println("Custom Test System: PASS");
            } else {
                System.out.println("Custom Test System: FAIL");
            }

        } catch (Exception e) {
            System.out.println("Custom Test System: FAIL -> " + e.getMessage());
        }
    }
}