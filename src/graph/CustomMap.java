package graph;

public class CustomMap<K, V> {

    private CustomList<Entry<K, V>> entries;

    public CustomMap() {
        entries = new CustomList<>();
    }

    public boolean containsKey(K key) {
        for (int i = 0; i < entries.size(); i++) {
            Entry<K, V> entry = entries.get(i);

            if (entry.getKey().equals(key)) {
                return true;
            }
        }
        return false;
    }

    public V get(K key) {
        for (int i = 0; i < entries.size(); i++) {
            Entry<K, V> entry = entries.get(i);

            if (entry.getKey().equals(key)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public void put(K key, V value) {
        for (int i = 0; i < entries.size(); i++) {
            Entry<K, V> entry = entries.get(i);

            if (entry.getKey().equals(key)) {
                entry.setValue(value); // update
                return;
            }
        }

        entries.add(new Entry<>(key, value)); // insert
    }

    public V remove(K key) {
        for (int i = 0; i < entries.size(); i++) {
            Entry<K, V> entry = entries.get(i);

            if (entry.getKey().equals(key)) {
                V value = entry.getValue();
                entries.removeAt(i);
                return value;
            }
        }
        return null;
    }

    public int size() {
        return entries.size();
    }

    public boolean isEmpty() {
        return entries.size() == 0;
    }

    public CustomList<K> keySet() {
        CustomList<K> keys = new CustomList<>();

        for (int i = 0; i < entries.size(); i++) {
            keys.add(entries.get(i).getKey());
        }

        return keys;
    }
}