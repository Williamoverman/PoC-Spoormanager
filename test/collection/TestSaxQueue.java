package collection;

import nl.saxion.cds.collection.SaxQueue;
import nl.saxion.cds.collection.exceptions.EmptyCollectionException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxQueue {
    private SaxQueue<Integer> queue;

    @BeforeEach
    public void setup() {
        queue = new SaxQueue<>();

        queue.push(1);
        queue.push(2);
        queue.push(3);
        queue.push(4);
        queue.push(5);
    }

    @Test
    void GivenAQueue_WhenPushingElement_ThenElementShouldBeLastInQueue() {
        assertEquals(1, queue.peek());

        queue.push(6);
        assertEquals(1, queue.peek());
    }

    @Test
    void GivenANewQueue_WhenUsingPop_ThenShouldThrowException() {
        SaxQueue<Integer> newQueue = new SaxQueue<>();

        assertThrows(EmptyCollectionException.class, newQueue::pop);
    }

    @Test
    void GivenAQueue_WhenUsingPop_ThenShouldRemoveFirstInQueue() {
        //remove top (1) size should be 4 and element on top should be 2 now
        assertEquals(1, queue.pop());
        assertEquals(4, queue.getSize());
        assertEquals(2, queue.peek());

        //remove new top (2) size should be 3 and element on top should be 3 now
        assertEquals(2, queue.pop());
        assertEquals(3, queue.getSize());
        assertEquals(3, queue.peek());
    }

    @Test
    void GivenANewQueue_WhenUsingPeek_ThenShouldThrowException() {
        SaxQueue<Integer> newQueue = new SaxQueue<>();

        assertThrows(EmptyCollectionException.class, newQueue::peek);
    }

    @Test
    void GivenAQueue_WhenUsingPeek_ThenShouldSeeFirstInQueue() {
        assertEquals(1, queue.peek());

        //remove first
        queue.pop();

        assertEquals(2, queue.peek());
    }

    @Test
    void GivenAQueue_WhenUsingGetSize_ConfirmChangesAreCorrect() {
        assertEquals(5, queue.getSize());
        System.out.println(queue.graphViz());

        // clear
        queue.clear();

        assertEquals(0, queue.getSize());
    }

    @Test
    void GivenAQueue_WhenUsingClear_ConfirmChangesAreCorrect() {
        assertEquals(5, queue.getSize());

        // clear
        queue.clear();

        assertEquals(0, queue.getSize());
        assertThrows(EmptyCollectionException.class, queue::peek);
    }

    @Test
    void GivenANewQueue_WhenIteratorNextIsCalled_ShouldThrowException() {
        SaxQueue<Integer> newQueue = new SaxQueue<>();

        Iterator<Integer> iterator = newQueue.iterator();

        assertThrows(IndexOutOfBoundsException.class, iterator::next);
    }

    @Test
    void GivenAQueue_WhenCallingToString_ConfirmChangesAreCorrect() {
        assertEquals("[1, 2, 3, 4, 5]", queue.toString());
    }

    @Test
    void GivenAQueue_WhenIteratingThroughIt_ConfirmChangesAreCorrect() {
        Iterator<Integer> iterator = queue.iterator();

        assertEquals(1, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(2, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(3, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(4, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(5, iterator.next());
        assertFalse(iterator.hasNext());
    }
}
