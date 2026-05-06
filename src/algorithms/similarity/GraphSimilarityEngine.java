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

        // Map nodes by spatial position (CRITICAL for your system)
        CustomMap<String, T> map1 = buildPositionMap(nodes1);
        CustomMap<String, T> map2 = buildPositionMap(nodes2);

        int commonNodes = 0;
        double edgeSimilarityTotal = 0.0;
        int edgeComparisons = 0;
        
        
        
        
		return 0;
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