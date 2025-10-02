package collection;

import nl.saxion.cds.collection.SaxHeap;
import nl.saxion.cds.collection.exceptions.EmptyCollectionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxMinHeap {
    private SaxHeap<Integer> heap;
    private SaxHeap<Integer> newHeap;

    @BeforeEach
    void createSampleHeap() {
        heap = new SaxHeap<>(Integer::compareTo);
        heap.push(13);
        heap.push(21);
        heap.push(16);
        heap.push(19);
        heap.push(31);
        heap.push(24);
        heap.push(68);
        heap.push(65);
        heap.push(26);
        heap.push(32);

        newHeap = new SaxHeap<>(Integer::compareTo);
    }

    @Test
    void GivenSampleHeap_ConfirmCorrectContent() {
        assertEquals(10, heap.getSize());
        assertEquals(13, heap.peek());
        assertEquals("[13, 19, 16, 21, 31, 24, 68, 65, 26, 32]", heap.toString());
        System.out.println(heap.graphViz());
    }

    @Test
    void GivenSampleHeap_WhenEmptying_ConfirmCorrectSequenceOfValues() {
        assertEquals(13, heap.pop());
        assertEquals(16, heap.pop());
        assertEquals(19, heap.pop());
        assertEquals(21, heap.pop());
        assertEquals(24, heap.pop());
        assertEquals(26, heap.pop());
        assertEquals(31, heap.pop());
        assertEquals(32, heap.pop());
        assertEquals(65, heap.pop());
        assertEquals(68, heap.pop());
        assertEquals(0, heap.getSize());
        assertThrows(EmptyCollectionException.class, heap::pop);
    }

    @Test
    void GivenAHeap_WhenCallingGetSize_ConfirmChangesAreCorrect() {
        assertEquals(10, heap.getSize());
    }

    @Test
    void GivenAHeap_WhenClearing_ConfirmHeapIsEmpty() {
        heap.clear();
        assertEquals(0, heap.getSize());
    }

    @Test
    void GivenANewHeap_WhenAddingElement_ThenSizeShouldIncrease() {
        newHeap.push(5);
        assertEquals(1, newHeap.getSize());
    }

    @Test
    void GivenAHeap_WhenAddingMultipleElements_ConfirmChangesAreCorrect() {
        newHeap.push(10);
        newHeap.push(20);
        newHeap.push(30);
        newHeap.push(40);
        assertEquals(4, newHeap.getSize());
    }

    @Test
    void GivenAHeap_WhenAddingElements_ThenHeapShouldBeMaintained() {
        newHeap.push(50);
        newHeap.push(30);
        newHeap.push(40);
        newHeap.push(10);
        newHeap.push(20);

        assertEquals(10, newHeap.pop());
        assertEquals(20, newHeap.pop());
        assertEquals(30, newHeap.pop());
    }

    @Test
    void GivenAHeap_WhenAddingDuplicateElements_ThenBothShouldBeAdded() {
        newHeap.push(15);
        newHeap.push(15);
        newHeap.push(15);
        assertEquals(3, newHeap.getSize());
    }

    @Test
    void GivenANewHeap_WhenRemovingElement_ThenShouldThrowException() {
        assertThrows(EmptyCollectionException.class, () -> newHeap.pop());
    }

    @Test
    void GivenAHeap_WhenRemovingElement_ThenSizeShouldDecrease() {
        heap.pop();
        assertEquals(9, heap.getSize());
    }

    @Test
    void GivenANewHeap_WhenRemovingElements_ConfirmChangesAreCorrect() {
        newHeap.push(5);
        newHeap.push(8);
        newHeap.push(7);
        newHeap.push(9);

        assertEquals(5, newHeap.pop());
        assertEquals(7, newHeap.pop());
        assertEquals(8, newHeap.pop());
        assertEquals(9, newHeap.pop());
        assertEquals(0, newHeap.getSize());
    }

    @Test
    void GivenANewHeap_WhenPeeking_ThenShouldThrowException() {
        assertThrows(EmptyCollectionException.class, () -> newHeap.peek());
    }

    @Test
    void GivenAHeap_WhenPeeking_ShouldReturnSmallestValue() {
        assertEquals(13, heap.peek());

        heap.pop();
        assertEquals(16, heap.peek());
    }

    @Test
    void GivenAHeap_WhenIteratingThroughIt_ConfirmChangesAreCorrect() {
        Iterator<Integer> iterator = heap.iterator();

        assertTrue(iterator.hasNext());
        assertEquals(13, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(19, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(16, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(21, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(31, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(24, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(68, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(65, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(26, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(32, iterator.next());
        assertFalse(iterator.hasNext());
    }
}
