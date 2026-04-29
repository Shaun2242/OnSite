package data_structures;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class CustomList<T> implements Iterable<T>{

    private T[] data;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public CustomList() {
        this.capacity = 10;
        this.size = 0;
        this.data = (T[]) new Object[capacity];
    }

    // ADD ELEMENT
    public void add(T item) {
        if (size == capacity) {
            resize();
        }
        data[size] = item;
        size++;
    }

    // GET ELEMENT
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        return data[index];
    }
    
    //more like r
    public void set(int index, T value) {
        if(index < 0 || index >= size) 
        {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        data[index] = value;
    }

    // REMOVE AT INDEX
    //update to return removed element
    public T removeAt(int index) {
        if(index < 0 || index >= size) 
        {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }

        T removed = data[index];

        for(int i = index; i < size - 1; i++){
            data[i] = data[i + 1];
        }

        data[size - 1] = null;
        size--;

        return removed;
    }

    // SIZE
    public int size() {
        return size;
    }

    // IS EMPTY
    public boolean isEmpty() {
        return size == 0;
    }

    // CONTAINS
    public boolean contains(T item) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(item)) {
                return true;
            }
        }
        return false;
    }

    // RESIZE ARRAY
    @SuppressWarnings("unchecked")
    private void resize() {
        capacity = capacity * 2;
        T[] newData = (T[]) new Object[capacity];

        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }

        data = newData;
    }
    
    
    public void reverse() {
        int left = 0;
        int right = size - 1;

        while(left < right) 
        {
            T temp = data[left];
            data[left] = data[right];
            data[right] = temp;

            left++;
            right--;
        }
    }
    

    @Override
    public String toString() {

        if (size == 0) {
            return "[]";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < size; i++) {
            sb.append(data[i]);

            if (i < size - 1) {
                sb.append(" -> ");
            }
        }

        sb.append("]");
        return sb.toString();
    }

	@Override
	public Iterator<T> iterator() {
		// TODO Auto-generated method stub
	    return new Iterator<T>() {

	        private int index = 0;

	        @Override
	        public boolean hasNext() {
	            return index < size;
	        }

	        @Override
	        public T next() {
	            if (!hasNext()) 
	            {
	                throw new NoSuchElementException();
	            }
	            return data[index++];
	        }
	    };
	}	

}