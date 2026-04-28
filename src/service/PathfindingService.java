package service;

import algorithms.pathfinding.AStar;
import algorithms.pathfinding.Dijkstra;
import algorithms.pathfinding.IPathfindingAlgorithm;
import graph.CustomList;
import graph.Graph;
import graph.Node;

import java.util.HashMap;
import java.util.Map;

public class PathfindingService {

	//key - a character A or D for either AStar or Dijkstra
	//value - instance of either algorithm class implementations
    private final Map<Character, IPathfindingAlgorithm<Node>> algorithms;

    public PathfindingService() {
    	
        algorithms = new HashMap<>();//create empty table
        algorithms.put('A', new AStar<>());//add 'A' key, and map it to an instance of AStar
        algorithms.put('D', new Dijkstra<>());//add 'D' key, and map it to an instance of Dijkstra
        
        //toDelete() - remind me
        /*Basically:
         * key | value
         * 'A' | AStar<>
         * 'D' | Dijkstra<>
         */     
    }
    public CustomList<Node> find(char type, Graph graph, Node start, Node end) {

    	//enfore caps
    	char key = Character.toUpperCase(type);
    	//algorithms.get returns instance of either AStar or Dijkstra to store in algo 
    	IPathfindingAlgorithm<Node> algo = algorithms.get(key);

        //Accepted/available keys are A and D. Anything else returns null because they dont exist or map to any instance defined
        if (algo == null) {
        	//thus shout at them
            throw new IllegalArgumentException("Unknown algorithm: " + type);
        }     
        
        //otherwise, findPath
        return algo.findPath(graph, start, end);
    }
}