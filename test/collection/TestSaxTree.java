package collection;

import nl.saxion.cds.collection.SaxBinarySearchTree;
import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import nl.saxion.cds.collection.exceptions.NullNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxTree {
    private SaxBinarySearchTree<Character> testTree;
    private SaxBinarySearchTree<Integer> newTree;

    @BeforeEach
    void setUp() {
        // Create sheet 17 example 1
        testTree = new SaxBinarySearchTree<>(Character::compareTo);
        testTree.add('D');
        testTree.add('B');
        testTree.add('F');
        testTree.add('A');
        testTree.add('C');
        testTree.add('E');
        testTree.add('G');

        newTree = new SaxBinarySearchTree<>(Integer::compareTo);
    }



    @Test
    public void GivenSampleTree_ConfirmCorrectInOrderSequence() {
        assertEquals("[A, B, C, D, E, F, G]", testTree.toString());
    }

    @Test
    void GivenANewTree_WhenCallingConstructor_ConfirmChangesAreCorrect() {
        assertNotNull(newTree);
        assertEquals(0, newTree.getSize());
        assertEquals(-1, newTree.getHeight()); // since root is null height = -1
    }

    @Test
    void GivenATree_WhenCallingGetSize_ReturnsCorrectSize() {
        assertEquals(7, testTree.getSize());
    }

    @Test
    void GivenATree_WhenCallingClear_ConfirmTreeIsEmpty() {
        testTree.clear();
        assertEquals(0, testTree.getSize());
    }

    @Test
    void GivenANewTree_WhenIteratingThroughIt_ShouldThrowException() {
        Iterator<Integer> iterator = newTree.iterator();
        assertThrows(ElementNotFoundException.class, iterator::next);
    }

    @Test
    void GivenATree_WhenIteratingThroughIt_ConfirmChangesAreCorrect() {
        Iterator<Character> iterator = testTree.iterator();

        assertTrue(iterator.hasNext());
        assertEquals('A', iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals('B', iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals('C', iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals('D', iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals('E', iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals('F', iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals('G', iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void GivenATree_WhenAddingNullElement_ShouldThrowException() {
        assertThrows(NullNotAllowedException.class, () -> { testTree.add(null); });
    }

    @Test
    void GivenATree_WhenAddingElementCharacterOrderFirst_ConfirmChangesAreCorrect() {
        testTree.add('A');
        testTree.add('D');
        testTree.add('H');
        assertEquals("[A, A, B, C, D, D, E, F, G, H]", testTree.toString());
        assertEquals(10, testTree.getSize());
    }

    @Test
    void GivenATree_WhenRemovingNullElement_ShouldThrowException() {
        assertThrows(NullNotAllowedException.class, () -> { testTree.remove(null); });
    }

    @Test
    void GivenATree_WhenRemovingElementThatDoesntExist_ShouldThrowException() {
        assertThrows(ElementNotFoundException.class, () -> { testTree.remove('Z'); });
    }

    @Test
    void GivenATree_WhenRemovingElements_ConfirmChangesAreCorrect() {
        testTree.remove('A');
        testTree.remove('D');
        testTree.remove('G');
        assertEquals("[B, C, E, F]", testTree.toString());
        assertEquals(4, testTree.getSize());
    }

    @Test
    void GivenANewTree_WhenAddingAndRemovingLotsOfItemInOrder_ConfirmChangesAreCorrect() {
        for (int i = 0; i < 250; i++) {
            newTree.add(i);
        }

        assertEquals(250, newTree.getSize());

        for (int i = 0; i < 250; i++) {
            newTree.remove(i);
        }

        assertEquals(0, newTree.getSize());
    }

    @Test
    void GivenANewTree_WhenAddingAndRemovingLotsOfItemInReverseOrder_ConfirmChangesAreCorrect() {
        for (int i = 250; i > 0; i--) {
            newTree.add(i);
        }

        assertEquals(250, newTree.getSize());

        for (int i = 250; i > 0; i--) {
            newTree.remove(i);
        }

        assertEquals(0, newTree.getSize());
    }

    @Test
    void GivenATree_WhenCallingContains_ShouldReturnTrue() {
        assertTrue(testTree.contains('A'));
        assertTrue(testTree.contains('F'));
        assertTrue(testTree.contains('D'));
    }

    @Test
    void GivenATree_WhenCallingContainsOnElementThatDoesNotExist_ShouldReturnFalse() {
        assertFalse(testTree.contains('Z'));
        assertFalse(testTree.contains('a'));
        assertFalse(testTree.contains('R'));
    }

    @Test
    void GivenANewTree_WhenCallingGetHeight_ShouldReturnCorrectHeight() {
        assertEquals(-1, newTree.getHeight());

        newTree.add(1);
        assertEquals(0, newTree.getHeight());

        newTree.add(4);
        newTree.add(5);
        assertEquals(1, newTree.getHeight());

        newTree.add(9);
        newTree.add(6);
        newTree.add(32);
        newTree.add(33);
        assertEquals(2, newTree.getHeight());

        newTree.add(36);
        assertEquals(3, newTree.getHeight());

        System.out.println(newTree.graphViz("getHeight"));
    }

    @Test
    void GivenATree_WhenCallingIsBalanced_ShouldReturnTrue() {
        assertTrue(testTree.isBalanced());
    }

    @Test
    void GivenANewTree_WhenAddingLotsOfItemsAndCallingIsBalanced_ShouldReturnTrue() {
        for (int i = 0; i < 500; i++) {
            newTree.add(i);
        }

        assertTrue(newTree.isBalanced());
        System.out.println(newTree.graphViz("isBalanced"));
    }

    @Test
    void GivenANewList_WhenTestingLeftRightBalanceCase_ConfirmChangesAreCorrect() {
        newTree.add(5);
        newTree.add(3);
        newTree.add(4);
        assertTrue(newTree.isBalanced());
        assertEquals("[3, 4, 5]", newTree.toString());
        assertEquals(1, newTree.getHeight());
    }

    @Test
    void GivenANewList_WhenTestingLeftLeftBalanceCase_ConfirmChangesAreCorrect() {
        newTree.add(5);
        newTree.add(4);
        newTree.add(3);
        assertTrue(newTree.isBalanced());
        assertEquals("[3, 4, 5]", newTree.toString());
        assertEquals(1, newTree.getHeight());
    }

    @Test
    void GivenANewList_WhenTestingRightLeftBalanceCase_ConfirmChangesAreCorrect() {
        newTree.add(5);
        newTree.add(7);
        newTree.add(6);
        assertTrue(newTree.isBalanced());
        assertEquals("[5, 6, 7]", newTree.toString());
        assertEquals(1, newTree.getHeight());
    }

    @Test
    void GivenANewList_WhenTestingRightRightBalanceCase_ConfirmChangesAreCorrect() {
        newTree.add(5);
        newTree.add(6);
        newTree.add(7);
        assertTrue(newTree.isBalanced());
        assertEquals("[5, 6, 7]", newTree.toString());
        assertEquals(1, newTree.getHeight());
    }
}