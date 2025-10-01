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
        return arrayList.getSize();
    }

    @Override
    public void clear() {
        arrayList.clear();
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
        int currentIndex = arrayList.getSize();
        arrayList.addElement(element);

        while (currentIndex > 0 && comparator.compare(arrayList.getElementAt(currentIndex), arrayList.getElementAt(parentPos(currentIndex))) < 0) {
            swap(currentIndex, parentPos(currentIndex));
            currentIndex = parentPos(currentIndex);
        }
    }

    /**
     * Removes the root element from this heap.
     *
     * @return the removed element.
     */
    @Override
    public T pop() throws EmptyCollectionException {
        if (arrayList.getSize() == 0)
            throw new EmptyCollectionException();

        return null;
    }

    @Override
    public T peek() throws EmptyCollectionException {
        if (arrayList.getSize() == 0)
            throw new EmptyCollectionException();

        return arrayList.getElementAt(0);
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

    private void swap(int i, int j) {
        T temp = arrayList.getElementAt(i);
        arrayList.setElementAt(arrayList.getElementAt(j), i);
        arrayList.setElementAt(temp, j);
    }

    private int leftChildPos(int i) {
        return 2 * i + 1;
    }

    private int rightChildPos(int i) {
        return 2 * i + 2;
    }

    private int parentPos(int i) {
        return (i - 1) / 2;
    }
}
