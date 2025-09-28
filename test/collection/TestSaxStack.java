package collection;

import nl.saxion.cds.collection.SaxStack;
import nl.saxion.cds.collection.exceptions.EmptyCollectionException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxStack {
    private SaxStack<Integer> stack;

    @BeforeEach
    public void setup() {
        stack = new SaxStack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
    }

    @Test
    void GivenAStack_WhenPushingElement_ThenElementShouldBeFirstInStack() {
        assertEquals(5, stack.peek());

        stack.push(6);
        assertEquals(6, stack.peek());

        stack.push(7);
        assertEquals(7, stack.peek());
    }

    @Test
    void GivenANewStack_WhenUsingPop_ThenShouldThrowException() {
        SaxStack<Integer> newStack = new SaxStack<>();

        assertThrows(EmptyCollectionException.class, newStack::pop);
    }

    @Test
    void GivenAStack_WhenUsingPop_ThenShouldRemoveTopOfStack() {
        //remove top (5) size should be 4 and element on top should be 4 now
        assertEquals(5, stack.pop());
        assertEquals(4, stack.getSize());
        assertEquals(4, stack.peek());

        //remove new top (4) size should be 3 and element on top should be 3 now
        assertEquals(4, stack.pop());
        assertEquals(3, stack.getSize());
        assertEquals(3, stack.peek());
    }

    @Test
    void GivenANewStack_WhenUsingPeek_ThenShouldThrowException() {
        SaxStack<Integer> newStack = new SaxStack<>();

        assertThrows(EmptyCollectionException.class, newStack::peek);
    }

    @Test
    void GivenAStack_WhenUsingPeek_ThenShouldSeeTopOfStack() {
        assertEquals(5, stack.peek());

        //remove top
        stack.pop();

        assertEquals(4, stack.peek());
    }

    @Test
    void GivenAStack_WhenUsingGetSize_ConfirmChangesAreCorrect() {
        assertEquals(5, stack.getSize());
        System.out.println(stack.graphViz());

        // clear
        stack.clear();

        assertEquals(0, stack.getSize());
    }

    @Test
    void GivenAStack_WhenUsingClear_ConfirmChangesAreCorrect() {
        assertEquals(5, stack.getSize());

        // clear
        stack.clear();

        assertEquals(0, stack.getSize());
        assertThrows(EmptyCollectionException.class, stack::peek);
    }

    @Test
    void GivenANewStack_WhenIteratorNextIsCalled_ShouldThrowException() {
        SaxStack<Integer> newStack = new SaxStack<>();

        Iterator<Integer> iterator = newStack.iterator();

        assertThrows(IndexOutOfBoundsException.class, iterator::next);
    }

    @Test
    void GivenAStack_WhenCallingToString_ConfirmChangesAreCorrect() {
        assertEquals("[5, 4, 3, 2, 1]", stack.toString());
    }

    @Test
    void GivenAStack_WhenIteratingThroughIt_ConfirmChangesAreCorrect() {
        Iterator<Integer> iterator = stack.iterator();

        assertEquals(5, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(4, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(3, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(2, iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals(1, iterator.next());
        assertFalse(iterator.hasNext());
    }
}
