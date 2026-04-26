package algorithms.pathfinding;

import graph.Node;

public interface IHeuristic<T extends Node> {

    double estimate(T a, T b);
}