package service;

import algorithms.pathfinding.AStar;
import algorithms.pathfinding.Dijkstra;
import algorithms.pathfinding.IPathfindingAlgorithm;
import data_structures.CustomList;
import data_structures.CustomMap;
import graph.Graph;
import graph.Node;

public class PathfindingService<T extends Node> {

	//key - a character A or D for either AStar or Dijkstra
	//value - instance of either algorithm class implementations
    private final CustomMap<Character, IPathfindingAlgorithm<T>> algorithms;

    public PathfindingService() {
    	
        algorithms = new CustomMap<>();//create empty table
        algorithms.put('A', new AStar<T>());//add 'A' key, and map it to an instance of AStar
        algorithms.put('D', new Dijkstra<T>());//add 'D' key, and map it to an instance of Dijkstra
        
        //toDelete() - remind me
        /*Basically:
         * key | value
         * 'A' | AStar<>
         * 'D' | Dijkstra<>
         */     
    }
    public CustomList<T> find(char type, Graph<T> graph, T start, T end) {

    	//enfore caps
    	char key = Character.toUpperCase(type);
    	//algorithms.get returns instance of either AStar or Dijkstra to store in algo 
    	IPathfindingAlgorithm<T> algo = algorithms.get(key);

        //Accepted/available keys are A and D. Anything else returns null because they dont exist or map to any instance defined
        if (algo == null) {
        	//thus shout at them
            throw new IllegalArgumentException("Unknown algorithm: " + type);
        }     
        
        //otherwise, findPath
        return algo.findPath(graph, start, end);
    }
}