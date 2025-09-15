package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.ElementNotFoundException;

import java.util.Comparator;
import java.util.Iterator;

public class SaxArrayList<T> implements SaxIndexedCollection<T> {
    // Minimal size of the internal array for default constructor
    private static final int MINIMUM_SIZE = 16;
    // Extending means doubling in size, until the size is bigger than this maximum extension size
    private static final int MAXIMUM_EXTENSION = 256;
    private Comparator<T> lastComparator = null; // Comparator used by last sorting

    // Java prohibits creating an array with a generic type, so we use Object
    private Object[] elements;
    // Number of elements in use
    private int size = 0;

    public SaxArrayList() {
        this(MINIMUM_SIZE);
    }

    public SaxArrayList(int capacity) {
        elements = new Object[capacity];
    }

    // SaxCollection methods

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null; // to clear the reference to the element, so it can be garbage collected if no more references exist
        }
        size = 0;
    }

    @Override
    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    // Ignore this for coverage
    @IgnoreCoverage
    public String graphViz(String name) {
        var builder = new StringBuilder();
        builder.append("digraph ");
        builder.append(name);
        builder.append(" {\n");
        for (int i = 0; i < size - 1; ++i) {
            T from = (T) elements[i];
            T to = (T) elements[i + 1];
            builder.append(String.format("\"%s\" -> \"%s\"\n", (from == null ? "NULL_" + i : from.toString()), (to == null ? "NULL_" + (i + 1) : to.toString())));
        }
        builder.append("}");
        return builder.toString();
    }

    @Override
    public String toString() {
        return defaultToString();
    }

    // SaxIndexedCollection methods

    @Override
    public void addElement(T element) throws IndexOutOfBoundsException {
        int index = checkAndExtendSize(size);
        elements[index] = element;
        resetSorted();
    }

    @Override
    public void addElementAt(T element, int index) throws IndexOutOfBoundsException {
        elements[checkAndExtendSize(index)] = element;
        resetSorted();
    }

    @Override
    public void setElementAt(T element, int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(Integer.toString(index));
        elements[index] = element;
        resetSorted();
    }

    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    @Override
    public T getElementAt(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(Integer.toString(index));
        return (T) elements[index];
    }

    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    @Override
    public T getLastElement() throws IndexOutOfBoundsException {
        if (size == 0)
            throw new IndexOutOfBoundsException("empty collection");
        return (T) elements[size - 1];
    }

    @Override
    // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
    @SuppressWarnings("unchecked")
    public T removeElementAt(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(Integer.toString(index));
        T value = (T) elements[index];
        if (index < --size) {
            // shift all element one to the left (removing the element to delete)
            System.arraycopy(elements, index + 1, elements, index, size - index);
        }
        elements[size] = null; // this element no longer contains valid info
        resetSorted();
        return value;
    }

    @Override
    public boolean isSorted() {
        return lastComparator != null;
    }

    /**
     * Recursively do a quick sort (in place) on the elements in ascending order.
     */
    @Override
    public void sort(Comparator<T> comparator) {
        if (size <= 1)
            return;

        lastComparator = comparator;

        quickSort(elements, 0, size - 1, comparator);
    }

    /**
     * Sorts part of the array with the QuickSort method.
     * QuickSort puts all smaller elements on the left side of a pivot,
     * and all bigger elements on the right side.
     * It then repeats this until the whole array is sorted.
     *
     * @param sequence   the array to sort
     * @param low        first index of the part to sort
     * @param high       last index of the part to sort
     * @param comparator compares two elements (smaller, equal, bigger)
     */
    private void quickSort(Object[] sequence, int low, int high, Comparator<T> comparator) {
        if (low < high) {
            int pivotIndex = quickSortHelper(sequence, low, high, comparator);

            quickSort(sequence, low, pivotIndex - 1, comparator);
            quickSort(sequence, pivotIndex + 1, high, comparator);
        }
    }

    /**
     * Splits the array around a pivot element.
     * Smaller or equal values go left, bigger values go right.
     * The pivot ends up in the correct position.
     *
     * @param sequence   the array to split
     * @param low        first index
     * @param high       last index (pivot position)
     * @param comparator compares two elements
     * @return the index of the pivot after splitting
     */
    private int quickSortHelper(Object[] sequence, int low, int high, Comparator<T> comparator) {
        T pivot = (T) sequence[high];
        int j = low - 1;

        for (int i = low; i < high; i++) {
            if (comparator.compare((T) sequence[i], pivot) <= 0) {
                j++;
                Object temp = sequence[i];
                sequence[i] = sequence[j];
                sequence[j] = temp;
            }
        }

        Object temp = sequence[j + 1];
        sequence[j + 1] = sequence[high];
        sequence[high] = temp;

        return j + 1;
    }

    /**
     * Search a collection lineair, or binary if it is sorted, to find an equal element.
     *
     * @param element element to search for
     * @return index in the collection
     * @throws ElementNotFoundException if not found
     */
    @Override
    public int getIndexOfElement(T element) throws ElementNotFoundException {
        int index = 0;

        if (isSorted()) {
            int left = 0;
            int right = size - 1;

            while (left <= right) {
                int middle = (left + right) / 2;
                int cmp = lastComparator.compare(getElementAt(middle), element);

                if (cmp == 0)
                    return middle;
                else if (cmp > 0)
                    right = middle - 1;
                else
                    left = middle + 1;
            }
        } else {
            for (int i = 0; i < size; i++) {
                if (elements[i].equals(element))
                    return index;

                index++;
            }
        }

        throw new ElementNotFoundException((element == null) ? "NULL" : element.toString());
    }

    /**
     * Check if the array of elements can hold another element and if not extend the array.
     * Make room on position index and adjust size.
     *
     * @param index position where to make room for a new element, valid from 0 up to size (size == add at end)
     * @return index
     * @throws IndexOutOfBoundsException index < 0 or > size
     */
    private int checkAndExtendSize(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException(Integer.toString(index));
        if (elements.length < size + 1) {
            // extend array by doubling in size if size is smaller than the maximum extension
            int capacity = elements.length < MAXIMUM_EXTENSION ? elements.length << 1 : elements.length + MAXIMUM_EXTENSION;
            var newElements = new Object[capacity];
            // copy existing elements
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
        if (index < size) {
            // Make room for the new element
            System.arraycopy(elements, index, elements, index + 1, size - index);
        }
        ++size;
        return index;
    }

    /**
     * Mark list as not sorted.
     */
    private void resetSorted() {
        lastComparator = null;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {

            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }

            @Override
            // Do no type checking; a Java hack, because we store objects of a generic type T in an Object array
            @SuppressWarnings("unchecked")
            public T next() {
                return (T) elements[currentIndex++];
            }

            // Remove is not necessary; just for demonstration purposes / as a challenge
            @Override
            public void remove() {
                SaxArrayList.this.removeElementAt(currentIndex - 1);
            }
        };
    }
}
