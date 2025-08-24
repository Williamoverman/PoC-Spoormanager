package collection;

import nl.saxion.cds.collection.SaxHeap;
import nl.saxion.cds.collection.exceptions.EmptyCollectionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestSaxMinHeap {
    private SaxHeap<Integer> heap;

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
}
