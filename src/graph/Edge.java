package graph;

public class Edge <T extends Node>{
    private final T source;
    private final T target;
    private final double weight;

    public Edge(T source, T target, double weight) {
        this.source = source;
        this.target = target;
        this.weight = weight;
    }

    public T getSource() { 
    	return source; }
    public T getTarget() { 
    	return target; }
    public double getWeight() { 
    	return weight; }

    @Override
    public String toString() {
        return source + " -> " + target + " (" + weight + ")";
    }
}