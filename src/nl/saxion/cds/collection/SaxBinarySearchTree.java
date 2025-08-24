package nl.saxion.cds.collection;

import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import nl.saxion.cds.collection.exceptions.NullNotAllowedException;

import java.util.Comparator;
import java.util.Iterator;

/**
 * A binary search tree, in which each element is stored in a node, which can reference to a left
 * child node and a right child node and where the element of the left child (if any) is smaller or
 * equal than that the element of the parent node while the element of the right child (if any) node
 * is always bigger.
 *
 * @param <T> the type of elements to store
 */
public class SaxBinarySearchTree<T> implements SaxCollection<T> {
    private final Comparator<T> comparator;

    /**
     * Create a SaxBinarySearchTree
     *
     * @param comparator the Comparator to compare different T's
     */
    public SaxBinarySearchTree(Comparator<T> comparator) {
        this.comparator = comparator;
    }

    // *** SaxCollection methods ***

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

    public void add(T element) throws NullNotAllowedException {
        // TODO: implement method
    }

    /**
     * Removes the provided element from this binary search tree.
     *
     * @param element the element to remove.
     * @throws ElementNotFoundException if the element is not found.
     */
    public void remove(T element) throws ElementNotFoundException, NullNotAllowedException {
        // TODO: implement method
    }

    /**
     * Use comparator to find an element.
     *
     * @param element element to search for
     * @return if the element is found (node with an element which compare as 0)
     */
    public boolean contains(T element) {
        // TODO: implement method
        return false;
    }

    /**
     * Determine the longest path (number of edges) from the root to a leaf.
     *
     * @return counted edges
     */
    public int getHeight() {
        // TODO: implement method
        return 0;
    }

    /**
     * Determine if every node in the tree is balanced i.e. difference in height of
     * the child nodes of every node is no more than 1.
     *
     * @return if the BST is balanced or not.
     */
    public boolean isBalanced() {
        // TODO: implement method
        return false;
    }
}
