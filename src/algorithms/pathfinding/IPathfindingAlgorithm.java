package algorithms.pathfinding;


import graph.CustomList;
import graph.Graph;
import graph.Node;

public interface IPathfindingAlgorithm<T extends Node> {

    CustomList<T> findPath(Graph<T> graph, T start, T goal);
}