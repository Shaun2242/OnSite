package algorithms.pathfinding;
import java.util.List;

import graph.Graph;
import graph.Node;

public interface IPathfindingAlgorithm<T extends Node> {

    List<T> findPath(Graph graph, T start, T goal);
}