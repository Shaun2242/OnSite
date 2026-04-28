package graph;

public class Entry {

    public Node key;
    public CustomList<Edge> value;

    public Entry(Node key, CustomList<Edge> value) {
        this.key = key;
        this.value = value;
    }

    //for debugging
    @Override
    public String toString() {
        return key + " -> " + value;
    }
}