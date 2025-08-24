package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.DuplicateKeyException;
import nl.saxion.cds.collection.exceptions.KeyNotFoundException;

import java.util.Iterator;

public class SaxHashMap<K, T> implements SaxCollection<T> {

    public SaxHashMap() {
        // TODO: implement method
    }

    public SaxHashMap(int capacity) {
        // TODO: implement method

    }

    @Override
    public int getSize() {
        // TODO: implement method
        return 0;
    }

    @Override
    public void clear() {
        // TODO: implement method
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
        // TODO: implement method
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
        // TODO: implement method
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
        // TODO: implement method
    }

    /**
     * Remove the element which is mapped with the key from the collection
     *
     * @param key key which is mapped to element
     * @return the element which is removed from the collection
     * @throws KeyNotFoundException if the key is not part oif the collection
     */
    public T remove(K key) throws KeyNotFoundException {
        // TODO: implement method
        throw new KeyNotFoundException(key.toString());
    }

    /**
     * Returns the keys.
     *
     * @return a copy of an indexable collection of keys.
     */
    public SaxList<K> getKeys() {
        // TODO: implement method
        return null;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                // TODO: implement method
                return false;
            }

            @Override
            public T next() {
                // TODO: implement method
                throw new IndexOutOfBoundsException();
            }
        };
    }
}
