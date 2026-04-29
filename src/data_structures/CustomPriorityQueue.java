package data_structures;

public class CustomPriorityQueue<T> {

    private CustomList<T> data;

    public CustomPriorityQueue() {
        data = new CustomList<>();
    }

    // ADD ELEMENT
    public void add(T item) {
        data.add(item);
    }

    // CHECK IF EMPTY
    public boolean isEmpty() {
        return data.size() == 0;
    }

    // POLL (REMOVE SMALLEST BASED ON DISTANCE MAP)
    public T poll(CustomMap<T, Double> distance) {

        if (isEmpty()) {
            return null;
        }

        int bestIndex = 0;
        T bestNode = data.get(0);
        double bestDistance = distance.get(bestNode);

        for (int i = 1; i < data.size(); i++) {

            T current = data.get(i);
            double currentDistance = distance.get(current);

            if (currentDistance < bestDistance) {
                bestDistance = currentDistance;
                bestNode = current;
                bestIndex = i;
            }
        }

        data.removeAt(bestIndex);
        return bestNode;
    }
}