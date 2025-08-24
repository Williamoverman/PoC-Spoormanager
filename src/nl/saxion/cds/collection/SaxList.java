package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.ElementNotFoundException;

import java.util.Comparator;
import java.util.Iterator;

public class SaxList<T> implements SaxIndexedCollection<T> {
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
     * Add an element to the end of a list
     *
     * @param element the element to add to this collection.
     */
    @Override
    public void addElement(T element) {
        // TODO: implement method
    }

    /**
     * Add (insert) an element at the given index
     *
     * @param element the element to add to this collection.
     * @param index   where the element is inserted.
     * @throws IndexOutOfBoundsException when the index references an invalid position
     */
    @Override
    public void addElementAt(T element, int index) throws IndexOutOfBoundsException {
        // TODO: implement method
        throw new IndexOutOfBoundsException(index);
    }

    @Override
    public void setElementAt(T element, int index) throws IndexOutOfBoundsException {
        // TODO: implement method
        throw new IndexOutOfBoundsException(index);
    }

    @Override
    public T getElementAt(int index) throws IndexOutOfBoundsException {
        // TODO: implement method
        throw new IndexOutOfBoundsException(index);
    }

    @Override
    public T getLastElement() throws IndexOutOfBoundsException {
        // TODO: implement method
        throw new IndexOutOfBoundsException();
    }

    @Override
    public T removeElementAt(int index) throws IndexOutOfBoundsException {
        // TODO: implement method
        throw new IndexOutOfBoundsException(index);
    }

    @Override
    public boolean isSorted() {
        // TODO: implement method
        return false;
    }

    /**
     * Sort the collection in place in ascending order,
     * using a simple O(N2) sorting algorithm: selection sort
     *
     * @param comparator sorting comparator
     */
    @Override
    public void sort(Comparator<T> comparator) {
        // TODO: implement method
    }

    @Override
    public int getIndexOfElement(T element) throws ElementNotFoundException {
        // TODO: implement method
        throw new ElementNotFoundException(element.toString());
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
