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
    private class Node {
        T data;
        Node left, right;
        int height;

        Node(T data) {
            this.data = data;
            this.height = 0;
        }
    }

    private final Comparator<T> comparator;
    private Node root;
    private int size;

    /**
     * Create a SaxBinarySearchTree
     *
     * @param comparator the Comparator to compare different T's
     */
    public SaxBinarySearchTree(Comparator<T> comparator) {
        this.comparator = comparator;
        this.root = null;
        this.size = 0;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        StringBuilder sb = new StringBuilder();
        sb.append("digraph ").append(name).append(" {\n");
        sb.append("  node [shape=circle];\n");
        if (root != null) {
            graphVizHelper(root, sb);
        }
        sb.append("}\n");
        return sb.toString();
    }

    private void graphVizHelper(Node node, StringBuilder sb) {
        if (node.left != null) {
            sb.append("  \"").append(node.data).append("\" -> \"").append(node.left.data).append("\";\n");
            graphVizHelper(node.left, sb);
        }
        if (node.right != null) {
            sb.append("  \"").append(node.data).append("\" -> \"").append(node.right.data).append("\";\n");
            graphVizHelper(node.right, sb);
        }
    }

    @Override
    public String toString() {
        return defaultToString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private SaxStack<Node> stack = new SaxStack<>();

            {
                pushLeft(root);
            }

            private void pushLeft(Node node) {
                while (node != null) {
                    stack.push(node);
                    node = node.left;
                }
            }

            @Override
            public boolean hasNext() {
                return stack.getSize() > 0;
            }

            @Override
            public T next() {
                if (!hasNext())
                    throw new ElementNotFoundException("Element not found");

                Node node = stack.pop();
                T result = node.data;

                if (node.right != null) {
                    pushLeft(node.right);
                }

                return result;
            }
        };
    }

    /**
     * Adds the provided element to the tree
     *
     * @param element element to add
     * @throws NullNotAllowedException if element is null
     */
    public void add(T element) throws NullNotAllowedException {
        if (element == null)
            throw new NullNotAllowedException();

        root = addHelper(root, element);
        size++;
    }

    /**
     * Recursive method to help add something to the tree
     *
     * @param current current node were at
     * @param element element to add
     * @return balanced version of the tree with new element
     */
    private Node addHelper(Node current, T element) {
        if (current == null)
            return new Node(element);

        if (comparator.compare(element, current.data) <= 0)
            current.left = addHelper(current.left, element);
        else
            current.right = addHelper(current.right, element);

        updateHeight(current);
        return balance(current);
    }

    /**
     * Removes the provided element from this binary search tree.
     *
     * @param element the element to remove.
     * @throws ElementNotFoundException if the element is not found.
     */
    public void remove(T element) throws ElementNotFoundException, NullNotAllowedException {
        if (element == null)
            throw new NullNotAllowedException();
        if (!contains(element))
            throw new ElementNotFoundException("Element not found");
        root = removeHelper(root, element);
        size--;
    }

    /**
     * Recursive method to help remove element from tree
     *
     * @param current Node we are currently at
     * @param element element to remove
     * @return balanced version of the tree without the element
     */
    private Node removeHelper(Node current, T element) {
        if (current == null)
            return null;

        int cmp = comparator.compare(element, current.data);
        if (cmp < 0)
            current.left = removeHelper(current.left, element);
        else if (cmp > 0)
            current.right = removeHelper(current.right, element);
        else {
            if (current.left == null) return current.right;
            if (current.right == null) return current.left;
            Node minNode = findMin(current.right);
            current.data = minNode.data;
            current.right = removeHelper(current.right, minNode.data);
        }

        updateHeight(current);
        return balance(current);
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    /**
     * Use comparator to find an element.
     *
     * @param element element to search for
     * @return if the element is found (node with an element which compare as 0)
     */
    public boolean contains(T element) {
        return containsHelper(root, element);
    }

    /**
     * Recurisve method to check if tree contains an element
     *
     * @param current current node to go from
     * @param element element to check for
     * @return true or false if its in the tree or not
     */
    private boolean containsHelper(Node current, T element) {
        if (current == null)
            return false;

        int cmp = comparator.compare(element, current.data);
        if (cmp == 0)
            return true;
        else if (cmp < 0)
            return containsHelper(current.left, element);
        else
            return containsHelper(current.right, element);
    }

    /**
     * Determine the longest path (number of edges) from the root to a leaf.
     *
     * @return counted edges
     */
    public int getHeight() {
        return root == null ? -1 : root.height;
    }

    /**
     * Determine the longest path (number of edges) from the current node to a leaf.
     *
     * @param current the node to count height from
     * @return counted edges
     */
    private int getHeight(Node current) {
        return current == null ? -1 : current.height;
    }

    /**
     * Determine if every node in the tree is balanced i.e. difference in height of
     * the child nodes of every node is no more than 1.
     *
     * @return if the BST is balanced or not.
     */
    public boolean isBalanced() {
        return isBalancedHelper(root);
    }

    /**
     * Recursive method to help calculate if a tree is balanced by checking left and right recursively aswell
     * as the absolute value of balance
     *
     * @param current current node
     * @return true or false based on if the tree is balanced or not
     */
    private boolean isBalancedHelper(Node current) {
        if (current == null)
            return true;

        int balance = getBalance(current);
        return Math.abs(balance) <= 1 && isBalancedHelper(current.left) && isBalancedHelper(current.right);
    }

    /**
     * gets balance of the current node
     *
     * @param current the given node
     * @return the balance factor of the current node
     */
    private int getBalance(Node current) {
        if (current == null)
            return 0;
        return getHeight(current.left) - getHeight(current.right);
    }

    /**
     * Update the height of the current node
     *
     * @param current the node to update the height of
     */
    private void updateHeight(Node current) {
        if (current != null)
            current.height = Math.max(getHeight(current.left), getHeight(current.right)) + 1;
    }

    /**
     * balance the tree from current node using the slides left-right, left-left, right-left and right-right cases.
     *
     * @param current the current node to balance
     * @return the new root of the (sub)tree
     */
    private Node balance(Node current) {
        int balance = getBalance(current);

        if (balance > 1) {
            if (getBalance(current.left) < 0) // left right case
                current.left = rotateLeft(current.left);
            return rotateRight(current); // left left case
        } else if (balance < -1) {
            if (getBalance(current.right) > 0) // right left case
                current.right = rotateRight(current.right);
            return rotateLeft(current); // right right case
        }
        return current;
    }

    /**
     * Rotates the subtree to the left around the current node.
     * used to fix (right-right, right-left cases).
     *
     * @param current the root node of the unbalanced subtree
     * @return the new root after rotation
     */
    private Node rotateLeft(Node current) {
        Node right = current.right;
        Node left = right.left;
        right.left = current;
        current.right = left;
        updateHeight(current);
        updateHeight(right);
        return right;
    }

    /**
     * Rotates the subtree to the right around the current node.
     * used to fix (left-left, left right cases).
     *
     * @param current the root node of the unbalanced subtree
     * @return the new root after rotation
     */
    private Node rotateRight(Node current) {
        Node left = current.left;
        Node right = left.right;
        left.right = current;
        current.left = right;
        updateHeight(current);
        updateHeight(left);
        return left;
    }
}