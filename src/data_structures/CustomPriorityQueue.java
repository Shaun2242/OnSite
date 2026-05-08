package data_structures;

import graph.Node;

public class CustomPriorityQueue<T extends Node> {

    private CustomList<PQEntry<T>> heap;

    public CustomPriorityQueue() {
        heap = new CustomList<>();
    }

    public void add(PQEntry<T> entry) {
        heap.add(entry);
        upheap(heap.size() - 1);
    }

    public PQEntry<T> poll() {
        if (isEmpty()) {
            return null;
        }

        PQEntry<T> min = heap.get(0);

        //Move last element to root
        PQEntry<T> last = heap.removeAt(heap.size() - 1);

        if (!isEmpty()) {
            heap.set(0, last);
            downheap(0);
        }

        return min;
    }

    public PQEntry<T> peek() {
        if (isEmpty()) return null;
        return heap.get(0);
    }

    public boolean isEmpty() {
        return heap.size() == 0;
    }

    public int size() {
        return heap.size();
    }

    private void upheap(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if(heap.get(index).compareTo(heap.get(parent)) >= 0) 
            {
                break;
            }

            swap(index, parent);
            index = parent;
        }
    }

    private void downheap(int index) {
        int size = heap.size();

        while(true) 
        {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if(left < size && heap.get(left).compareTo(heap.get(smallest)) < 0) 
            {
                smallest = left;
            }

            if(right < size && heap.get(right).compareTo(heap.get(smallest)) < 0){
                smallest = right;
            }

            if(smallest == index) break;

            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        PQEntry<T> temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}