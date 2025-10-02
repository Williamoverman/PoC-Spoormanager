package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.EmptyCollectionException;

import java.util.Iterator;

public class SaxStack<T> implements SaxOrderedCollection<T> {
    private final SaxList<T> list = new SaxList<>();

    /**
     * Add first in list since its a stack
     *
     * @param value value to add
     */
    @Override
    public void push(T value) {
        list.addElementAt(value, 0);
    }

    /**
     * Removes the first element in the stack
     *
     * @return the removed element
     * @throws EmptyCollectionException if the stack is empty
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if (list.getSize() == 0)
            throw new EmptyCollectionException();

        return list.removeElementAt(0);
    }

    /**
     * Gets the first element of the stack without removing it
     *
     * @return the first element
     * @throws EmptyCollectionException if stack is empty
     */
    @Override
    public T peek() throws EmptyCollectionException {
        if (list.getSize() == 0)
            throw new EmptyCollectionException();

        return list.getElementAt(0);
    }

    /**
     * Gets the stack size
     *
     * @return stack size
     */
    @Override
    public int getSize() {
        return list.getSize();
    }

    /**
     * Clears the stack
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
