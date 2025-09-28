package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.DuplicateKeyException;
import nl.saxion.cds.collection.exceptions.KeyNotFoundException;
import nl.saxion.cds.collection.exceptions.NullNotAllowedException;

import java.util.Iterator;

public class SaxHashMap<K, T> implements SaxCollection<T> {
    private class Item<K, T> {
        K key;
        T value;
        Item<K, T> next;

        public Item(K key, T value, Item<K, T> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Item<K, T>[] items;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    public SaxHashMap() {
        this(DEFAULT_CAPACITY);
    }

    public SaxHashMap(int capacity) {
        this.items = new Item[capacity];
        this.size = 0;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void clear() {
        items = new Item[items.length];
        size = 0;
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        // TODO: implement method
        return "";
    }

    @Override
    public String toString() {
        return defaultToString();
    }

    /**
     * Does the given key equals a given key in the key's collection?
     *
     * @param key key to search for
     * @return if the key exists
     */
    public boolean containsKey(K key) {
        int index = hash(key);
        Item<K, T> current = items[index];
        while (current != null) {
            if (current.key.equals(key))
                return true;
            current = current.next;
        }

        return false;
    }

    /**
     * Get an element which is mapped to the key.
     *
     * @param key key which is mapped to element to be found
     * @return the element mapped to the key
     * @throws KeyNotFoundException if the key is not part of the collection
     */
    public T get(K key) {
        int index = hash(key);
        Item<K, T> current = items[index];
        while (current != null) {
            if (current.key.equals(key))
                return current.value;
            current = current.next;
        }

        throw new KeyNotFoundException(key.toString());
    }

    /**
     * Add the element which will be mapped to the key.
     * A duplicate key will throw a DuplicateKeyException.
     *
     * @param key     key which is mapped to element
     * @param element the element to add
     * @throws DuplicateKeyException if the key is already part of the collection
     */
    public void put(K key, T element) throws DuplicateKeyException {
        int index = hash(key);
        Item<K, T> current = items[index];
        while (current != null) {
            if (current.key.equals(key))
                throw new DuplicateKeyException(key.toString());
            current = current.next;
        }

        items[index] = new Item<>(key, element, items[index]);
        size++;
    }

    /**
     * Remove the element which is mapped with the key from the collection
     *
     * @param key key which is mapped to element
     * @return the element which is removed from the collection
     * @throws KeyNotFoundException if the key is not part oif the collection
     */
    public T remove(K key) throws KeyNotFoundException {
        int index = hash(key);
        Item<K, T> current = items[index];
        Item<K, T> prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null)
                    items[index] = current.next;
                else
                    prev.next = current.next;
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }

        throw new KeyNotFoundException(key.toString());
    }

    /**
     * Returns the keys.
     *
     * @return a copy of an indexable collection of keys.
     */
    public SaxList<K> getKeys() {
        SaxList<K> keys = new SaxList<>();

        for (Item<K, T> item : items) {
            Item<K, T> current = item;
            while (current != null) {
                keys.addElement(current.key);
                current = current.next;
            }
        }

        return keys;
    }

    /**
     * Calculates the index for the key
     * @param key The key for which the index will be caluclated
     * @return index
     */
    private int hash(K key) {
        if (key == null)
            throw new NullNotAllowedException();

        return Math.abs(key.hashCode() % items.length);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private int currentIndex = 0;
            private Item<K, T> currentNode = null;
            private int currentSize = 0;

            @Override
            public boolean hasNext() {
                return currentSize < size;
            }

            @Override
            public T next() {
                if (!hasNext())
                    throw new IndexOutOfBoundsException();

                while (currentNode == null && currentIndex < items.length) {
                    currentNode = items[currentIndex++];
                }

                T value = currentNode.value;
                currentNode = currentNode.next;
                currentSize++;
                return value;
            }
        };
    }
}
