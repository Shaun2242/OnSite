package algorithms.pathfinding;

import data_structures.CustomList;
import data_structures.CustomMap;
import data_structures.CustomPriorityQueue;
import data_structures.PQEntry;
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
	@Override
	public CustomList<T> findPath(Graph<T> graph, T start, T end) {
			
		//T - node, Double - Distance from start | basically a distance table
		CustomMap<T, Double> distance = new CustomMap<>(); //will store known distance from start node to every node
		
		//T - node, T where we came from
		CustomMap<T, T> prev = new CustomMap<>(); // will track previous node
		
		//node with smallest distance from start has highest priority
		CustomPriorityQueue<T> pq = new CustomPriorityQueue<>();
		
		CustomList<T> allNodes = graph.getAllNodes();
	
		for (int i = 0; i < allNodes.size(); i++) {
			T node = allNodes.get(i);

			distance.put(node, Double.MAX_VALUE); //set initial distance to inf (check declaration of "distance")
		}
		
		distance.put(start, 0.0); //start node has distance zero
		pq.add(new PQEntry<>(start, 0.0)); // FIXED: must wrap in PQEntry
		
		//main loop
		while(!pq.isEmpty()) {

			PQEntry<T> entry = pq.poll(); // FIXED: poll returns PQEntry
			T current = entry.getNode();
			
			// stale entry check (important due to duplicates in heap)
			if (entry.getPriority() > distance.get(current)) {
				continue; //to review at the end: optional optimization but required for correctness
			}
			
			if(current.equals(end)) break; //if end is reached, stop/break
			
			//iterates through edges of current nodes
			CustomList<Edge<T>> edges = graph.getEdges(current);
	
			for (int i = 0; i < edges.size(); i++) {
	
			    Edge<T> e = edges.get(i);
			    
			    if(e.getWeight() < 0) 
			    {
			        throw new IllegalArgumentException("Dijkstra does not support negative edge weights");
			    }
	
			    T neighbor = e.getTarget(); 
	
			    //distance(start to current) + distance(current to neighbor)
			    double newDistance = distance.get(current) + e.getWeight();
	
			    //if new distance is shorter than what we prev knew...
			    if (newDistance < distance.get(neighbor)) {
			    	//update new shorter distance(desired)
			        distance.put(neighbor, newDistance);
			        //track path
			        prev.put(neighbor, current); //the shortest path to neighbor comes through current
			        //re-queue
			        pq.add(new PQEntry<>(neighbor, newDistance)); // FIXED
			    }
			}		
		}
		
		//If the end node was never reached (still at MAX_VALUE), then no valid path exists.
		//then Return an empty list to indicate disconnected graph.
		if (!start.equals(end) && distance.get(end) == Double.MAX_VALUE) {
			return new CustomList<>();
		}
			
		return reconstruct(prev, end);
	}
	

	//where the actual path comes from
    private CustomList<T> reconstruct(CustomMap<T, T> prev, T end) {

    	CustomList<T> path = new CustomList<>(); //create a path list(stores nodes from start to end)
        
        T current = end; //start from end

        //loop backwards until you reach start node (null - start node has no prev node)
        while (current != null) {
            path.add(current);//Add current node to path list
            current = prev.get(current);// set current to prev, thus moving backwards in path iteratively
        }
        

        //note movement was backward, same as storage
        path.reverse();//hence reverse
        return path;
    }

}