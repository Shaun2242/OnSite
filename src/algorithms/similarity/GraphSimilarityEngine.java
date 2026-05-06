package algorithms.similarity;


import data_structures.CustomList;
import data_structures.CustomMap;
import graph.Graph;
import graph.Node;



public class GraphSimilarityEngine<T extends Node> implements IGraphSimilarity<T> {

	//returns percentage of similarity
	@Override
	public double compare(Graph<T> g1, Graph<T> g2) {
        if(g1 == null || g2 == null){
            throw new IllegalArgumentException("Graphs cannot be null");
        }
        
        CustomList<T> nodes1 = g1.getAllNodes();
        CustomList<T> nodes2 = g2.getAllNodes();

        //Map nodes by spatial position
        CustomMap<String, T> map1 = buildPositionMap(nodes1);
        CustomMap<String, T> map2 = buildPositionMap(nodes2);

        int commonNodes = 0;
        double edgeSimilarityTotal = 0.0;
        int edgeComparisons = 0;
        
        CustomList<String> keys1 = map1.keySet();

        for(int i = 0; i < keys1.size(); i++) {

            String key = keys1.get(i);

            T node1 = map1.get(key);
            T node2 = map2.get(key);

            if(node2 == null) {
                continue;
            }

            commonNodes++;

            CustomList<T> neighbors1 = g1.getNeighbors(node1);
            CustomList<T> neighbors2 = g2.getNeighbors(node2);

            CustomMap<String, T> neighborMap2 = buildPositionMap(neighbors2);

            for(int j = 0; j < neighbors1.size(); j++) 
            {

                T neigh1 = neighbors1.get(j);
                String neighKey = positionKey(neigh1);

                T neigh2 = neighborMap2.get(neighKey);

                if(neigh2 != null) 
                {

                    double w1 = g1.getEdgeWeight(node1, neigh1);
                    double w2 = g2.getEdgeWeight(node2, neigh2);

                    double edgeSim = edgeWeightSimilarity(w1, w2);

                    edgeSimilarityTotal = edgeSimilarityTotal + edgeSim;
                    edgeComparisons = edgeComparisons + 1;
                }
            }
        }

        //Node similarity--
        int totalNodes = nodes1.size();

        if(nodes2.size() > totalNodes){
            totalNodes = nodes2.size();
        }

        double nodeScore;

        if(totalNodes == 0){
        	
            nodeScore = 0;
            
        }else{
        	
            nodeScore = (double) commonNodes / totalNodes;
        }

        //Edge similarity---
        double edgeScore;

        if(edgeComparisons == 0){
        	
            edgeScore = 0;
            
        }else{
        	
            edgeScore = edgeSimilarityTotal / edgeComparisons;
        }

        //Final score---
        double finalScore = (0.6 * nodeScore) + (0.4 * edgeScore);
        double percentage = finalScore * 100;
        return percentage;
	}
	
	//helpers--
	
    private CustomMap<String, T> buildPositionMap(CustomList<T> nodes) {

        CustomMap<String, T> map = new CustomMap<>();

        for(int i = 0; i < nodes.size(); i++){

            T node = nodes.get(i);
            String key = positionKey(node);

            map.put(key, node);
        }

        return map;
    }
    
    private String positionKey(Node node) {
        return (int) node.getX() + "_" + (int) node.getY();
    }
	
    @SuppressWarnings("unused")
    private double edgeWeightSimilarity(double w1, double w2) {

        double difference = Math.abs(w1 - w2);
        double max = w1;

        if(w2 > max){
            max = w2;
        }

        double epsilon = 0.000001;
        double result = 1.0 - (difference / (max + epsilon));

        return result;
    }

}