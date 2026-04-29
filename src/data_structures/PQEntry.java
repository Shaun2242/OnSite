package data_structures;

import graph.Node;

public class PQEntry<T extends Node> implements Comparable<PQEntry<T>> {

    private final T node;
    private double priority; //In our case, a distance

    public PQEntry(T node, double priority) {
        this.node = node;
        this.priority = priority;
    }

    public T getNode() {
        return node;
    }

    public double getPriority() {
        return priority;
    }

    public void setPriority(double priority) {
        this.priority = priority;
    }

    @Override
    public int compareTo(PQEntry<T> other) {
        return Double.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return node + " (" + priority + ")";
    }
}