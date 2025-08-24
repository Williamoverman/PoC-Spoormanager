package collection;

import nl.saxion.cds.collection.SaxBinarySearchTree;
import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import nl.saxion.cds.collection.exceptions.NullNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxTree {
    private SaxBinarySearchTree<Character> testTree;

    @BeforeEach
    void createSampleTree() {
        // Create sheet 17 example 1
        testTree = new SaxBinarySearchTree<>(Character::compareTo);
        testTree.add('D');
        testTree.add('B');
        testTree.add('F');
        testTree.add('A');
        testTree.add('C');
        testTree.add('E');
        testTree.add('G');
    }

    @Test
    public void GivenSampleTree_ConfirmCorrectInOrderSequence() {
        assertEquals("[A, B, C, D, E, F, G]", testTree.toString());
    }
}
