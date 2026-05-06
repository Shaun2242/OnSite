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
        
        CustomList<T> nodes1 = g1.getNodes();
        CustomList<T> nodes2 = g2.getNodes();

        // Map nodes by spatial position (CRITICAL for your system)
        CustomMap<String, T> map1 = buildPositionMap(nodes1);
        CustomMap<String, T> map2 = buildPositionMap(nodes2);

        int commonNodes = 0;
        double edgeSimilarityTotal = 0.0;
        int edgeComparisons = 0;
        
        
        
        
		return 0;
	}
	
	//helper
    @SuppressWarnings("unused")
	private double edgeWeightSimilarity(double w1, double w2) {
        double epsilon = 1e-6;
        return 1.0 - (Math.abs(w1 - w2) / (Math.max(w1, w2) + epsilon));
    }

}