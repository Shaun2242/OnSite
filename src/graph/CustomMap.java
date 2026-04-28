package graph;

public class CustomMap {
	
	private CustomList<Entry> entries;
	
	public CustomMap() {
	    entries = new CustomList<>();
	}
	
	public boolean containsKey(Node key) {

	    for (int i = 0; i < entries.size(); i++) {

	        Entry entry = entries.get(i);

	        if (entry.key.equals(key)) {
	            return true;
	        }
	    }

	    return false;
	}
	
	
	public CustomList<Edge> get(Node key) {

	    for (int i = 0; i < entries.size(); i++) {

	        Entry entry = entries.get(i);

	        if (entry.key.equals(key)) {
	            return entry.value;
	        }
	    }

	    return null; // key not found
	}
	
	public void put(Node key, CustomList<Edge> value) {

	    // 1. Check if key already exists
	    for (int i = 0; i < entries.size(); i++) {

	        Entry entry = entries.get(i);

	        if (entry.key.equals(key)) {
	            // update existing value
	            entry.value = value;
	            return;
	        }
	    }

	    // 2. If key does not exist, create new entry
	    Entry newEntry = new Entry(key, value);
	    entries.add(newEntry);
	}
	
	public void remove(Node key) {

	    for (int i = 0; i < entries.size(); i++) {

	        Entry entry = entries.get(i);

	        if (entry.key.equals(key)) {
	            entries.removeAt(i);
	            return;
	        }
	    }

	    throw new IllegalArgumentException("Key not found: " + key);
	}
	
	public CustomList<Node> keySet() {

	    CustomList<Node> keys = new CustomList<>();

	    for (int i = 0; i < entries.size(); i++) {

	        Entry entry = entries.get(i);
	        keys.add(entry.key);
	    }

	    return keys;
	}
	
	public CustomList<CustomList<Edge>> values() {

	    CustomList<CustomList<Edge>> allValues = new CustomList<>();

	    for (int i = 0; i < entries.size(); i++) {

	        Entry entry = entries.get(i);
	        allValues.add(entry.value);
	    }

	    return allValues;
	}
	
	
	


}
