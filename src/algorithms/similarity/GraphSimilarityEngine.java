package algorithms.similarity;

import data_structures.CustomList;
import graph.Graph;
import graph.Node;
import graph.Edge;

public class GraphSimilarityEngine<T extends Node> implements IGraphSimilarity<T> {

	//awaiting tests...
    @Override
    public double compare(Graph<T> g1, Graph<T> g2) {
        if(g1 == null || g2 == null) 
        {
            throw new IllegalArgumentException("Graphs cannot be null");
        }

        CustomList<T> nodes1 = g1.getAllNodes();
        CustomList<T> nodes2 = g2.getAllNodes();
        
        int nodeCount1 = nodes1.size();
        int nodeCount2 = nodes2.size();
        int edgeCount1 = countEdges(g1, nodes1);
        int edgeCount2 = countEdges(g2, nodes2);

        double nodeCountScore = ratioScore(nodeCount1, nodeCount2);
        double edgeDensityScore = ratioScore(edgeDensity(nodeCount1, edgeCount1), edgeDensity(nodeCount2, edgeCount2));
        double averageDegreeScore = ratioScore(averageDegree(nodeCount1, edgeCount1), averageDegree(nodeCount2, edgeCount2));
        double weightScore = ratioScore(averageWeight(g1, nodes1), averageWeight(g2, nodes2));

        return (nodeCountScore + edgeDensityScore + averageDegreeScore + weightScore) / 4.0;
    }

    private int countEdges(Graph<T> graph, CustomList<T> nodes) {
        int edgeCount = 0;
        for(int i = 0; i < nodes.size(); i++){
            edgeCount += graph.getEdges(nodes.get(i)).size();
        }
        return edgeCount;
    }

    private double averageWeight(Graph<T> graph, CustomList<T> nodes) {
        double totalWeight = 0.0;
        int edgeCount = 0;

        for(int i = 0; i < nodes.size(); i++) {
            CustomList<Edge<T>> edges = graph.getEdges(nodes.get(i));
            for(int j = 0; j < edges.size(); j++) 
            {
                totalWeight += edges.get(j).getWeight();
                edgeCount++;
            }
        }

        if(edgeCount == 0) 
        {
            return 0.0;
        }
        return totalWeight / edgeCount;
    }

    private double edgeDensity(int nodeCount, int edgeCount) {
        if(nodeCount <= 1){
            return 0.0;
        }
        return (double) edgeCount / (double) (nodeCount * (nodeCount - 1));
    }

    private double averageDegree(int nodeCount, int edgeCount) {
        if(nodeCount == 0)
        {
            return 0.0;
        }
        return (double) edgeCount / nodeCount;
    }

    private double ratioScore(double a, double b) {
        if(a == 0.0 && b == 0.0) {
            return 1.0;
        }
        double max = Math.max(a, b);
        if(max == 0.0) {
            return 1.0;
        }
        return Math.min(a, b) / max;
    }
}