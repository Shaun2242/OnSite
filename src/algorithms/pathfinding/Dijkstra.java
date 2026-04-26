package algorithms.pathfinding;

import java.util.*;
import java.util.List;

import graph.Edge;
import graph.Graph;
import graph.Node;

public class Dijkstra <T extends Node> implements IPathfindingAlgorithm<T>{

	/*
	 * param graph - node structures and connections -> map
	 * param start - entry node (start line)
	 * param end - exit node (finish line)
	 * return list (ordered) of nodes in the line of the shortest path(what we want)
	*/
	@SuppressWarnings("unchecked")
	@Override
	public List<T> findPath(Graph graph, T start, T end) {
		
		//T - node, Double - Distance from start | basically a distance table
		Map<T, Double> distance = new HashMap<>(); //will store known distance from start node to every node
		//T - node, T where we came from
		Map<T, T> prev = new HashMap<>(); // will track previous node
		
		//node with smallest distance from start has highest priority
		PriorityQueue<T> pq = new PriorityQueue<>(Comparator.comparingDouble(distance::get));
		
		for(Node n : graph.getAllNodes()) {
			T node = (T) n; //cast generic node to T type
			distance.put(node, Double.MAX_VALUE); //set initial distance to inf (check declaration of "distance")
		}
		
		distance.put(start, 0.0); //start node has distance zero
		pq.add(start); //push start node into queue
		
		//main loop
		while(!pq.isEmpty()) {
			T current = pq.poll(); //pick node with smallest distance so far
			if(current.equals(end)) break; //if end is reached, stop/break
			
			//iterates through edges of current nodes
			for(Edge e : graph.getEdges(current)) {
			    T neighbor = (T) e.getTarget(); //destination node of edge

			    //distance(start to current) + distance(cuurent to neighbor)
			    double newDistance = distance.get(current) + e.getWeight();

			    //if new distance is shorter than what we prev knew...
			    if (newDistance < distance.get(neighbor)) {
			    	//update new shorter dustance(desired)
			        distance.put(neighbor, newDistance);
			        //track path
			        prev.put(neighbor, current);//the shortest path to neighbor comes through current
			        //re-queue
			        pq.add(neighbor);//Reconsider this node later using its updated (shorter) distance
			    }
			}		
		}
			
		return null;
	}
	

}
