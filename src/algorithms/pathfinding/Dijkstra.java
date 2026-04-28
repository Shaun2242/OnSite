package algorithms.pathfinding;



import graph.Edge;
import graph.Graph;
import graph.Node;
import graph.CustomPriorityQueue;

import java.util.Collections;

import graph.CustomList;

public class Dijkstra <T extends Node> implements IPathfindingAlgorithm<T>{

	/*
	 * param graph - node structures and connections -> map
	 * param start - entry node (start line)
	 * param end - exit node (finish line)
	 * return list (ordered) of nodes in the line of the shortest path(what we want)
	*/
	@SuppressWarnings("unchecked")
	@Override
	public CustomList<T> findPath(Graph graph, T start, T end) {
			
		//T - node, Double - Distance from start | basically a distance table
		java.util.Map<T, Double> distance = new java.util.HashMap<>(); //will store known distance from start node to every node
		
		//T - node, T where we came from
		java.util.Map<T, T> prev = new java.util.HashMap<>(); // will track previous node
		
		//node with smallest distance from start has highest priority
		CustomPriorityQueue<T> pq = new CustomPriorityQueue<>();
		
		CustomList<Node> allNodes = graph.getAllNodes();
	
		for (int i = 0; i < allNodes.size(); i++) {
			Node n = allNodes.get(i);
			T node = (T) n; //cast generic node to T type
			distance.put(node, Double.MAX_VALUE); //set initial distance to inf (check declaration of "distance")
		}
		
		distance.put(start, 0.0); //start node has distance zero
		pq.add(start); //push start node into queue
		
		//main loop
		while(!pq.isEmpty()) {
			T current = pq.poll(distance); //pick node with smallest distance so far
			
			
			if(current.equals(end)) break; //if end is reached, stop/break
			
			//iterates through edges of current nodes
			CustomList<Edge> edges = graph.getEdges(current);
	
			for (int i = 0; i < edges.size(); i++) {
	
			    Edge e = edges.get(i);
	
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
			
		return reconstruct(prev, end);
	}
	

	//where the actual path comes from
    private CustomList<T> reconstruct(java.util.Map<T, T> prev, T end) {

    	CustomList<T> path = new CustomList<>(); //create a path list(stores nodes from start to end)
        
        T current = end; //start from end

        //loop backwards until you reach start node (null - start node has no prev node)
        while (current != null) {
            path.add(current);//Add current node to path list
            current = prev.get(current);// set current to prev, thus moving backwards in path iteratively
        }

        //note movement was backward, same as storage
        //Collections.reverse(path);//hence reverse
        return path;
    }

}