package algorithms.pathfinding;


import data_structures.CustomList;
import graph.Graph;
import graph.Node;

public class AStar <T extends Node> implements IPathfindingAlgorithm<T>, IHeuristic<T>{

	@Override
	public CustomList<T> findPath(Graph<T> graph, T start, T goal) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public double estimate(T a, T b) {
		// TODO Auto-generated method stub
		return 0;
	}

}
