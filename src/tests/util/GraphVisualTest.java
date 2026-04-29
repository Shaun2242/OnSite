package tests.util;

import graph.Graph;
import graph.Node;
import tests.util.GraphVisualiser;

public class GraphVisualTest {

    public static void main(String[] args) {

        Graph<Node> graph = new Graph<>();

        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");

        graph.addNode(A);
        graph.addNode(B);
        graph.addNode(C);

        graph.addEdge(A, B, 1);
        graph.addEdge(B, C, 2);
        graph.addEdge(A, C, 5);

        //GraphVisualiser.render(graph);
    }
}