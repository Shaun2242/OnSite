package algorithms.pathfinding;

import data_structures.CustomList;
import data_structures.CustomMap;
import data_structures.CustomPriorityQueue;
import data_structures.PQEntry;
import graph.Edge;
import graph.Graph;
import graph.Node;


public class AStar <T extends Node> implements IPathfindingAlgorithm<T>, IHeuristic<T>{

	@Override //IPathfindingAlgorithm<T>
    public CustomList<T> findPath(Graph<T> graph, T start, T goal) {

        CustomMap<T, Double> distance = new CustomMap<>(); //g(n)
        CustomMap<T, T> prev = new CustomMap<>();

        CustomPriorityQueue<T> pq = new CustomPriorityQueue<>();

        CustomList<T> allNodes = graph.getAllNodes();

        for(int i = 0; i < allNodes.size(); i++) 
        {
            T node = allNodes.get(i);
            distance.put(node, Double.MAX_VALUE);
        }

        distance.put(start, 0.0);
        prev.put(start, null);

        //f(start) = g(start) + h(start)
        pq.add(new PQEntry<>(start, estimate(start, goal)));

        while(!pq.isEmpty()) 
        {
            PQEntry<T> entry = pq.poll();
            T current = entry.getNode();

            //stale entry check (must include heuristic)
            double currentBest = distance.get(current) + estimate(current, goal);
            if(entry.getPriority() > currentBest){
            	//skip
                continue;
            }

            if(current.equals(goal)) break;

            CustomList<Edge<T>> edges = graph.getEdges(current);

            for(int i = 0; i < edges.size(); i++) 
            {

                Edge<T> e = edges.get(i);

                if(e.getWeight() < 0){
                    throw new IllegalArgumentException("A* does not support negative weights");
                }

                T neighbor = e.getTarget();

                //defensive guard (in case graph is inconsistent)
                if(!distance.containsKey(neighbor)) {
                    distance.put(neighbor, Double.MAX_VALUE);
                }

                double newDistance = distance.get(current) + e.getWeight(); // g(n)

                if(newDistance < distance.get(neighbor)) {

                    distance.put(neighbor, newDistance);
                    prev.put(neighbor, current);

                    //f(n) = g(n) + h(n)
                    double h = estimate(neighbor, goal);
                    double priority = newDistance + h;

                    pq.add(new PQEntry<>(neighbor, priority));
                }
            }
        }

        if(!start.equals(goal) && distance.get(goal) == Double.MAX_VALUE) {
            return new CustomList<>();
        }

        return reconstruct(prev, goal);
    }
	
    private CustomList<T> reconstruct(CustomMap<T, T> prev, T end) {

        CustomList<T> path = new CustomList<>();
        T current = end;

        while(current != null){
            path.add(current);
            current = prev.get(current);
        }

        path.reverse();
        return path;
    }

	@Override //IHeuristic<T>
	public double estimate(T a, T b) {
		// TODO Auto-generated method stub
	    double dx = a.getX() - b.getX();
	    double dy = a.getY() - b.getY();
	    
	    return Math.sqrt(dx * dx + dy * dy);
	}

}
