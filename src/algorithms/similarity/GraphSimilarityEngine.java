package algorithms.similarity;

import data_structures.CustomList;
import data_structures.CustomMap;
import graph.Graph;
import graph.Node;
import graph.Edge;

public class GraphSimilarityEngine<T extends Node> implements IGraphSimilarity<T> {

	//awaiting tests...
    @Override
    public double compare(Graph<T> g1, Graph<T> g2) {

        CustomList<T> nodes1 = g1.getAllNodes();
        CustomList<T> nodes2 = g2.getAllNodes();

        CustomMap<String, T> map1 = buildNodeMap(nodes1);
        CustomMap<String, T> map2 = buildNodeMap(nodes2);

        int commonNodes = 0;

        double edgeSimilarityTotal = 0;
        int edgeComparisons = 0;

        CustomList<String> keys = map1.keySet();

        for (int i = 0; i < keys.size(); i++) {

            String key = keys.get(i);

            T n1 = map1.get(key);
            T n2 = map2.get(key);

            if (n2 == null) {
                continue;
            }

            commonNodes++;

            CustomList<Edge<T>> edges1 = g1.getEdges(n1);
            CustomList<Edge<T>> edges2 = g2.getEdges(n2);

            CustomMap<String, Double> edgeMap2 = buildEdgeWeightMap(edges2);

            for (int j = 0; j < edges1.size(); j++) {

                Edge<T> e1 = edges1.get(j);
                T target1 = e1.getTarget();

                String targetKey = positionKey(target1);

                Double w2 = edgeMap2.get(targetKey);

                if (w2 != null) {

                    double w1 = e1.getWeight();

                    double sim = edgeWeightSimilarity(w1, w2);

                    edgeSimilarityTotal = edgeSimilarityTotal + sim;
                    edgeComparisons = edgeComparisons + 1;
                }
            }
        }

        //NODE SCORE-----
        int totalNodes = nodes1.size();

        if (nodes2.size() > totalNodes) {
            totalNodes = nodes2.size();
        }

        double nodeScore;

        if (totalNodes == 0) {
            nodeScore = 0;
        } else {
            nodeScore = (double) commonNodes / totalNodes;
        }

        //EDGE SCORE---
        double edgeScore;

        if (edgeComparisons == 0) {
            edgeScore = 0;
        } else {
            edgeScore = edgeSimilarityTotal / edgeComparisons;
        }

        double finalScore = (0.6 * nodeScore) + (0.4 * edgeScore);

        return finalScore * 100;
    }

    //HELPERS------

    private CustomMap<String, T> buildNodeMap(CustomList<T> nodes) {

        CustomMap<String, T> map = new CustomMap<>();

        for (int i = 0; i < nodes.size(); i++) {
            T node = nodes.get(i);
            map.put(positionKey(node), node);
        }

        return map;
    }

    private CustomMap<String, Double> buildEdgeWeightMap(CustomList<Edge<T>> edges) {

        CustomMap<String, Double> map = new CustomMap<>();

        for (int i = 0; i < edges.size(); i++) {

            Edge<T> edge = edges.get(i);

            String key = positionKey(edge.getTarget());

            map.put(key, edge.getWeight());
        }

        return map;
    }

    private String positionKey(Node node) {
        return (int) node.getX() + "_" + (int) node.getY();
    }

    private double edgeWeightSimilarity(double w1, double w2) {

        double diff = Math.abs(w1 - w2);

        double max = w1;
        if (w2 > max) {
            max = w2;
        }

        return 1.0 - (diff / (max + 0.000001));
    }
}