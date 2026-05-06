package algorithms.similarity;


import graph.Graph;
import graph.Node;



public class GraphSimilarityEngine<T extends Node> implements IGraphSimilarity<T> {

	//returns percentage of similarity
	@Override
	public double compare(Graph<T> g1, Graph<T> g2) {
        if(g1 == null || g2 == null){
            throw new IllegalArgumentException("Graphs cannot be null");
        }
		return 0;
	}

}