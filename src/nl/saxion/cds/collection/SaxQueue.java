package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.EmptyCollectionException;

import java.util.Iterator;

public class SaxQueue<T> implements SaxOrderedCollection<T> {
    private final SaxList<T> list = new SaxList<>();

    /**
     * Add last in list since its a queue
     *
     * @param value value to add
     */
    @Override
    public void push(T value) {
        list.addElement(value);
    }

    /**
     * Remove the first element of the queue
     *
     * @return removed element
     * @throws EmptyCollectionException if the queue is empty
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if (list.getSize() == 0)
            throw new EmptyCollectionException();

        return list.removeElementAt(0);
    }

    /**
     * Gets the first element without removing it
     *
     * @return the first element
     * @throws EmptyCollectionException if the queue is empty
     */
    @Override
    public T peek() throws EmptyCollectionException {
        if (list.getSize() == 0)
            throw new EmptyCollectionException();

        return list.getElementAt(0);
    }

    /**
     * Gets the queue size
     *
     * @return the size
     */
    @Override
    public int getSize() {
        return list.getSize();
    }

    /**
     * Clear the queue
     *
     */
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
