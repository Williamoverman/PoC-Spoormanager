package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.EmptyCollectionException;

import java.util.Iterator;

public class SaxStack<T> implements SaxOrderedCollection<T> {
    private final SaxList<T> list = new SaxList<>();

    // Add first in list since its a stack
    @Override
    public void push(T value) {
        list.addElementAt(value, 0);
    }

    @Override
    public T pop() throws EmptyCollectionException {
        if (list.getSize() == 0)
            throw new EmptyCollectionException();

        return list.removeElementAt(0);
    }

    @Override
    public T peek() throws EmptyCollectionException {
        if (list.getSize() == 0)
            throw new EmptyCollectionException();

        return list.getElementAt(0);
    }

    @Override
    public int getSize() {
        return list.getSize();
    }

    @Override
    public void clear() {
        list.clear();
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        return list.graphViz(name);
    }

    @Override
    public String toString() {
        return defaultToString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < list.getSize();
            }

            @Override
            public T next() {
                if (!hasNext())
                    throw new IndexOutOfBoundsException();

                return list.getElementAt(index++);
            }
        };
    }
}
