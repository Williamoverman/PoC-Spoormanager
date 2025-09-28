package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.ElementNotFoundException;

import java.util.Comparator;
import java.util.Iterator;

public class SaxList<T> implements SaxIndexedCollection<T> {
    private class Node {
        T data;
        Node prev;
        Node next;

        public Node(T data) {
            this.data = data;
            prev = null;
            next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public SaxList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public int getSize() {
        return this.size;
    }

    @Override
    public void clear() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph DoublyLinkedList {\n");
        sb.append("    node [shape=record];\n");
        sb.append("    rankdir=LR;\n");

        Node current = head;
        int index = 0;

        while (current != null) {
            sb.append("    node").append(index)
                    .append(" [label=\"").append(current.data).append("\"];\n");
            current = current.next;
            index++;
        }

        for (int i = 0; i < index - 1; i++) {
            sb.append("    node").append(i).append(":next -> node").append(i + 1).append(":prev;\n");
            sb.append("    node").append(i + 1).append(":prev -> node").append(i).append(":next;\n");
        }

        sb.append("}\n");
        return sb.toString();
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
        Node newNode = new Node(element);
        if (head == null) {
            head = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
        }
        tail = newNode;
        size++;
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
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException(index);

        Node newNode = new Node(element);
        if (index == size) {
            addElement(element);
            return;
        } else if (index == 0) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        } else {
            Node currentNode = head;
            for (int i = 0; i < index; i++) {
                currentNode = currentNode.next;
            }
            newNode.prev = currentNode.prev;
            newNode.next = currentNode;
            currentNode.prev.next = newNode;
            currentNode.prev = newNode;
        }
        size++;
    }

    @Override
    public void setElementAt(T element, int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(index);

        Node currentNode = head;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }

        currentNode.data = element;
    }

    @Override
    public T getElementAt(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(index);

        Node currentNode = head;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }

        return currentNode.data;
    }

    @Override
    public T getLastElement() throws IndexOutOfBoundsException {
        if (size == 0)
            throw new IndexOutOfBoundsException();

        return tail.data;
    }

    @Override
    public T removeElementAt(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException(index);

        if (index == 0) {
            T data = head.data;
            head = head.next;
            if (head != null)
                head.prev = null;
            else
                tail = null;
            size--;
            return data;
        }

        Node currentNode = head;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }
        T data = currentNode.data;
        currentNode.prev.next = currentNode.next;
        if (currentNode.next != null)
            currentNode.next.prev = currentNode.prev;
        else
            tail = currentNode.prev;
        size--;
        return data;
    }

    @Override
    public boolean isSorted() {
        if (size <= 1)
            return true;

        Node current = head;
        Comparable<T> prevData = (Comparable<T>) current.data;
        current = current.next;
        while (current != null) {
            if (prevData.compareTo(current.data) > 0)
                return false;
            prevData = (Comparable<T>) current.data;
            current = current.next;
        }
        return true;
    }

    /**
     * Sort the collection in place in ascending order,
     * using a simple O(N2) sorting algorithm: selection sort (I used insertion sort since this was discussed with the teacher
     * and allowed since this is a doubly linked list)
     *
     * @param comparator sorting comparator
     */
    @Override
    public void sort(Comparator<T> comparator) {
        if (head == null || head.next == null)
            return;

        Node current = head.next;

        while (current != null) {
            // save next before altering
            Node nextNode = current.next;
            Node search = current.prev;

            while (search != null && comparator.compare(current.data, search.data) < 0)
                search = search.prev;

            // remove the element temporarily
            if (current.prev != null)
                current.prev.next = current.next;
            if (current.next != null)
                current.next.prev = current.prev;

            // insert at beginning if search is null
            if (search == null) {
                current.next = head;
                current.prev = null;
                head.prev = current;
                head = current;
            } else {
                current.next = search.next;
                current.prev = search;

                if (search.next != null)
                    search.next.prev = current;

                search.next = current;
            }

            current = nextNode;
        }
    }

    /**
     * Returns the index of the first specified element found
     * in this list, starting from the head.
     *
     * @param element the element we want to find
     * @return the index of the first specified element in the list
     * @throws ElementNotFoundException if the specified element is not found
     */
    @Override
    public int getIndexOfElement(T element) throws ElementNotFoundException {
        int index = 0;
        Node current = head;

        while (current != null) {
            if (current.data.equals(element))
                return index;

            current = current.next;
            index++;
        }

        throw new ElementNotFoundException(element.toString());
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Node current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext())
                    throw new ElementNotFoundException("No next element");

                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}
