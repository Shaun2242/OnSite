package algorithms.similarity;

import graph.Graph;
import graph.Node;

public interface IGraphSimilarity<T extends Node> {

	 double compare(Graph<T> g1, Graph<T> g2);
}
