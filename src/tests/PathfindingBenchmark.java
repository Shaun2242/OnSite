package tests;

import algorithms.pathfinding.IPathfindingAlgorithm;
import data_structures.CustomList;
import graph.Graph;
import graph.Node;

public class PathfindingBenchmark<T extends Node> {

    private final Graph<T> graph;
    private final T start;
    private final T goal;

    public PathfindingBenchmark(Graph<T> graph, T start, T goal) {
        this.graph = graph;
        this.start = start;
        this.goal = goal;
    }

    public void runBenchmark(
            IPathfindingAlgorithm<T> algo1, String name1,
            IPathfindingAlgorithm<T> algo2, String name2,
            int warmupRuns,
            int measuredRuns
    ) {

        System.out.println("=== PATHFINDING BENCHMARK ===");

        // 🔥 Warm-up phase (JIT optimization)
        for (int i = 0; i < warmupRuns; i++) {
            algo1.findPath(graph, start, goal);
            algo2.findPath(graph, start, goal);
        }

        System.out.println("Warm-up complete.\n");

        // Measure algo1
        double avg1 = measure(algo1, measuredRuns, name1);

        // Measure algo2
        double avg2 = measure(algo2, measuredRuns, name2);

        // Compare
        System.out.println("\n=== RESULTS ===");
        System.out.printf("%s avg: %.4f ms%n", name1, avg1);
        System.out.printf("%s avg: %.4f ms%n", name2, avg2);

        if (avg1 < avg2) {
            System.out.println(name1 + " is faster.");
        } else if (avg2 < avg1) {
            System.out.println(name2 + " is faster.");
        } else {
            System.out.println("Same performance.");
        }
    }

    private double measure(IPathfindingAlgorithm<T> algo, int runs, String name) {

        long totalTime = 0;

        for (int i = 0; i < runs; i++) {

            long startTime = System.nanoTime();

            CustomList<T> path = algo.findPath(graph, start, goal);

            long endTime = System.nanoTime();

            totalTime += (endTime - startTime);

            // Optional sanity check
            if (path == null || path.size() == 0) {
                System.out.println("Warning: " + name + " returned no path");
            }
        }

        double avgNs = (double) totalTime / runs;
        double avgMs = avgNs / 1_000_000.0;

        return avgMs;
    }
}