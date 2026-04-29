package tests.util;

import graph.Graph;
import graph.Node;
import graph.Edge;
import data_structures.CustomList;

import org.graphstream.graph.implementations.SingleGraph;

public class GraphVisualiser {

    private static boolean uiInitialized = false;
    private static org.graphstream.graph.Graph canvas;

    // =========================
    // INIT SINGLE WINDOW
    // =========================
    public static void init() {

        if (uiInitialized) return;

        System.setProperty("org.graphstream.ui", "swing");

        canvas = new SingleGraph("GRAPH_TEST_CANVAS");
        canvas.setStrict(false);
        canvas.setAutoCreate(false);

        canvas.setAttribute("ui.stylesheet",
                "node { fill-color: lightblue; size: 18px; text-size: 14px; }" +
                "edge { text-size: 12px; fill-color: grey; }");

        canvas.display();

        uiInitialized = true;
    }

    // =========================
    // RESET BETWEEN TESTS (IMPORTANT)
    // =========================
    public static void clear() {
        if (canvas != null) {
            canvas.clear();
        }
    }

    // =========================
    // RENDER GRAPH + PATH
    // =========================
    public static <T extends Node> void render(
            Graph<T> graph,
            CustomList<T> path
    ) {

        if (!uiInitialized) init();

        try {

            // -------------------------
            // NODES
            // -------------------------
            for (T node : graph.getAllNodes()) {

                String id = node.getId();

                if (canvas.getNode(id) == null) {
                    org.graphstream.graph.Node n = canvas.addNode(id);
                    n.setAttribute("ui.label", id);
                }
            }

            // -------------------------
            // EDGES
            // -------------------------
            for (T node : graph.getAllNodes()) {

                CustomList<Edge<T>> edges = graph.getEdges(node);

                for (int i = 0; i < edges.size(); i++) {

                    Edge<T> e = edges.get(i);

                    String from = e.getSource().getId();
                    String to   = e.getTarget().getId();

                    String edgeId = from + "->" + to;

                    if (canvas.getEdge(edgeId) == null) {

                        org.graphstream.graph.Edge ge =
                                canvas.addEdge(edgeId, from, to, true);

                        ge.setAttribute("ui.label",
                                String.format("%.1f", e.getWeight()));
                    }
                }
            }

            // -------------------------
            // PATH HIGHLIGHT
            // -------------------------
            if (path != null && path.size() > 1) {

                for (int i = 0; i < path.size(); i++) {

                    org.graphstream.graph.Node n =
                            canvas.getNode(path.get(i).getId());

                    if (n != null) {
                        n.setAttribute("ui.style",
                                "fill-color: red; size: 22px;");
                    }

                    if (i < path.size() - 1) {

                        String a = path.get(i).getId();
                        String b = path.get(i + 1).getId();

                        org.graphstream.graph.Edge e =
                                canvas.getEdge(a + "->" + b);

                        if (e != null) {
                            e.setAttribute("ui.style",
                                    "fill-color: red; size: 3px;");
                        }
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("[VISUAL ERROR] " + e.getMessage());
        }
    }
}