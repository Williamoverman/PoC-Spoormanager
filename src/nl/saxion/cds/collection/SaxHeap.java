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

    /**
     * Gets the size of the heap
     *
     * @return heap size
     */
    @Override
    public int getSize() {
        return arrayList.getSize();
    }

    /**
     * Clears heap
     *
     */
    @Override
    public void clear() {
        arrayList.clear();
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        return arrayList.graphViz(name);
    }

    @Override
    public String toString() {
        return arrayList.toString();
    }

    /**
     * Adds element to the heap
     *
     * @param element element to add
     */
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

        T min = arrayList.getElementAt(0);

        int currentSize = arrayList.getSize();
        if (currentSize > 1) {
            T last = arrayList.getElementAt(currentSize - 1);
            arrayList.setElementAt(last, 0);
        }

        arrayList.removeElementAt(currentSize - 1);
        if (currentSize > 1) {
            sink(0);
        }

        return min;
    }

    /**
     * Lets an element sink down in the heap until the heap property is restored.
     *
     * @param currentIndex index of the element that needs to sink
     */
    private void sink(int currentIndex) {
        int size = arrayList.getSize();
        while (leftChildPos(currentIndex) < size) {
            int left = leftChildPos(currentIndex);
            int right = rightChildPos(currentIndex);
            int smallest = currentIndex;

            if (left < size && comparator.compare(arrayList.getElementAt(left), arrayList.getElementAt(smallest)) < 0)
                smallest = left;
            if (right < size && comparator.compare(arrayList.getElementAt(right), arrayList.getElementAt(smallest)) < 0)
                smallest = right;
            if (smallest == currentIndex)
                break;

            swap(currentIndex, smallest);
            currentIndex = smallest;
        }
    }

    /**
     * Returns the root element (min element) without removing it
     *
     * @return root element (min)
     * @throws EmptyCollectionException if the heap is empty
     */
    @Override
    public T peek() throws EmptyCollectionException {
        if (arrayList.getSize() == 0)
            throw new EmptyCollectionException();

        return arrayList.getElementAt(0);
    }

    @Override
    public Iterator<T> iterator() {
        return arrayList.iterator();
    }

    /**
     * Swaps two elements
     *
     * @param i element i to swap with element j
     * @param j element j to swap with element i
     */
    private void swap(int i, int j) {
        T temp = arrayList.getElementAt(i);
        arrayList.setElementAt(arrayList.getElementAt(j), i);
        arrayList.setElementAt(temp, j);
    }

    /**
     * Calculates the index of the left child of a given node
     *
     * @param i index of the parent node
     * @return index of the left child
     */
    private int leftChildPos(int i) {
        return 2 * i + 1;
    }

    /**
     * Calculates the index of the right child of a given node
     *
     * @param i index of the parent node
     * @return index of right child
     */
    private int rightChildPos(int i) {
        return 2 * i + 2;
    }

    /**
     * Calculates the index for the parent of a given index
     *
     * @param i index of the child
     * @return index of the parent
     */
    private int parentPos(int i) {
        return (i - 1) / 2;
    }
}
