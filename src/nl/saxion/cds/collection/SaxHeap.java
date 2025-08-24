package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.EmptyCollectionException;

import java.util.Comparator;
import java.util.Iterator;

public class SaxHeap<T> implements SaxOrderedCollection<T> {
    private final Comparator<T> comparator;
    private final SaxArrayList<T> arrayList = new SaxArrayList<>();

    public SaxHeap(Comparator<T> comparator) {
        this.comparator = comparator;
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
        return arrayList.toString();
    }

    @Override
    public void push(T element) {
        // TODO: implement method
    }

    /**
     * Removes the root element from this heap.
     *
     * @return the removed element.
     */
    @Override
    public T pop() throws EmptyCollectionException {
        // TODO: implement method
        throw new EmptyCollectionException();
    }

    @Override
    public T peek() throws EmptyCollectionException {
        // TODO: implement method
        throw new EmptyCollectionException();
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
