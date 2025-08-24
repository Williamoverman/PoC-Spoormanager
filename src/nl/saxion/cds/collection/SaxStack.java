package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.EmptyCollectionException;

import java.util.Iterator;

public class SaxStack<T> implements SaxOrderedCollection<T> {
    private final SaxList<T> list = new SaxList<>();

    @Override
    public void push(T value) {
        // TODO: implement method
    }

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
