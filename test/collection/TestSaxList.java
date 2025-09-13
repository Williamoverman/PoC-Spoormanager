package collection;

import nl.saxion.cds.collection.SaxArrayList;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxList {
    private SaxList<String> list;

    @BeforeEach
    void createExampleList() {
        // Example from the Linear Data Structures and Hashing sheets
        list = new SaxList<>();
        list.addElement("2");
        list.addElement("23");
        list.addElement("a");
        list.addElement("dd");
        list.addElement("7a");
    }

    @Test
    void GivenAList_WhenCallingGetSize_ThenReturnTheNumberOfElements() {
        assertEquals(5, list.getSize());
    }

    @Test
    void GivenAList_WhenCallingClear_ThenListShouldBeEmpty() {
        list.clear();
        assertEquals(0, list.getSize());
        assertThrows(IndexOutOfBoundsException.class, () -> list.getLastElement());
        assertThrows(IndexOutOfBoundsException.class, () -> list.getElementAt(1));
    }

    @Test
    void GivenAList_WhenCallingClearAndAddingNewElement_ThenListShouldNoLongerBeEmpty() {
        list.clear();
        assertEquals(0, list.getSize()); //List should be empty now

        list.addElement("4");
        assertEquals(1, list.getSize()); // list should no longer be empty
        assertEquals("4", list.getElementAt(0));
    }

    @Test
    void GivenAList_WhenAddingExtraElement_ThenNewElementShouldBeTail() {
        list.addElement("5");
        assertEquals(6, list.getSize());
        assertEquals("5", list.getLastElement());
    }

    @Test
    void GivenANewList_WhenAddingOneElement_ThenElementShouldBeBothHeadAndTail() {
        SaxList<Integer> newList = new SaxList<>();
        newList.addElement(1);
        assertEquals(1, newList.getSize());
        assertEquals(1, newList.getLastElement());
        assertEquals(1, newList.getElementAt(0));
    }

    @Test
    void GivenAList_WhenCallingAddElementAtWithInvalidIndex_ThenShouldThrowException() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.addElementAt("a", -1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.addElementAt("a", 6));
    }


    @Test
    void GivenAList_WhenAddingAtIndexAndAddingItAtBeginning_ConfirmChangesAreCorrect() {
        list.addElementAt("g", 0);
        assertEquals(6, list.getSize());
        assertEquals("[g, 2, 23, a, dd, 7a]", list.toString());
    }

    @Test
    void GivenAList_WhenAddingAtIndex_ConfirmChangesAreCorrect() {
        list.addElementAt("g", 2);
        assertEquals(6, list.getSize());
        assertEquals("[2, 23, g, a, dd, 7a]", list.toString());
    }

    @Test
    void GivenAList_WhenAddingAtIndexAndAddingItLast_ConfirmChangesAreCorrect() {
        list.addElementAt("z", 5);
        assertEquals(6, list.getSize());
        assertEquals("z", list.getLastElement());
        assertEquals("[2, 23, a, dd, 7a, z]", list.toString());
    }

    @Test
    void GivenAList_WhenSettingElementWithInvalidIndex_ThenShouldThrowException() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.setElementAt("new", -1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.setElementAt("new", 5));
    }

    @Test
    void GivenAList_WhenSettingElementAtBeginning_ConfirmChangesAreCorrect() {
        list.setElementAt("new", 0);
        assertEquals(5, list.getSize());
        assertEquals("new", list.getElementAt(0));
        assertEquals("[new, 23, a, dd, 7a]", list.toString());
    }

    @Test
    void GivenAList_WhenSettingElementAt_ConfirmChangesAreCorrect() {
        list.setElementAt("new", 2);
        assertEquals(5, list.getSize());
        assertEquals("new", list.getElementAt(2));
        assertEquals("[2, 23, new, dd, 7a]", list.toString());
    }

    @Test
    void GivenAList_WhenSettingElementAtLast_ConfirmChangesAreCorrect() {
        list.setElementAt("new", 4);
        assertEquals(5, list.getSize());
        assertEquals("new", list.getLastElement());
        assertEquals("[2, 23, a, dd, new]", list.toString());
    }

    @Test
    void GivenAList_WhenGettingElementWithInvalidIndex_ThenShouldThrowException() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.getElementAt(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.getElementAt(5));
    }

    @Test
    void GivenAList_WhenGettingElementAtBeginning_ConfirmChangesAreCorrect() {
        assertEquals("2", list.getElementAt(0));
    }

    @Test
    void GivenAList_WhenGettingElementAt_ConfirmChangesAreCorrect() {
        assertEquals("a", list.getElementAt(2));
    }

    @Test
    void GivenAList_WhenGettingElementAtLast_ConfirmChangesAreCorrect() {
        assertEquals("7a", list.getElementAt(4));
    }

    @Test
    void GivenANewList_WhenGettingLastElementWithEmptyList_ThenShouldThrowException() {
        SaxList<Integer> newList = new SaxList<>();
        assertThrows(IndexOutOfBoundsException.class, newList::getLastElement);
    }

    @Test
    void GivenAList_WhenGettingLastElement_ConfirmChangesAreCorrect() {
        assertEquals("7a", list.getLastElement());
    }

    @Test
    void GivenAList_WhenRemovingElementAtWithInvalidIndex_ThenShouldThrowException() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeElementAt(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.removeElementAt(6));
    }

    @Test
    void GivenAList_WhenRemovingElementAtBeginning_ConfirmChangesAreCorrect() {
        assertEquals("2", list.removeElementAt(0));
        assertEquals(4, list.getSize());
        assertEquals("[23, a, dd, 7a]", list.toString());
    }

    @Test
    void GivenAList_WhenRemovingElementAt_ConfirmChangesAreCorrect() {
        assertEquals("a", list.removeElementAt(2));
        assertEquals(4, list.getSize());
        assertEquals("[2, 23, dd, 7a]", list.toString());
    }

    @Test
    void GivenAList_WhenRemovingElementAtLast_ConfirmChangesAreCorrect() {
        assertEquals("7a", list.removeElementAt(4));
        assertEquals(4, list.getSize());
        assertEquals("[2, 23, a, dd]", list.toString());
    }

    @Test
    void GivenANewListWithOneElement_WhenRemovingElementAt_ConfirmChangesAreCorrect() {
        SaxList<Integer> newList = new SaxList<>();
        newList.addElement(1);

        assertEquals(1, newList.removeElementAt(0));
        assertEquals(0, newList.getSize());
        assertEquals("[]", newList.toString());
    }

    @Test
    void GivenANewListWithOneElement_WhenCheckingIfSorted_ThenShouldReturnTrue() {
        SaxList<Integer> newList = new SaxList<>(); // new list
        assertTrue(newList.isSorted()); // empty list is considered sorted
        newList.addElement(1); // add 1 element
        assertTrue(newList.isSorted());
    }

    @Test
    void GivenANewList_WhenCheckingIfSorted_ThenShouldReturnTrue() {
        SaxList<Integer> newList = new SaxList<>();
        newList.addElement(1);
        newList.addElement(2);
        newList.addElement(3);
        newList.addElement(4);
        assertTrue(newList.isSorted());
    }

    @Test
    void GivenAList_WhenCheckingIfSorted_ThenShouldReturnFalse() {
        assertFalse(list.isSorted());
    }

    @Test
    void GivenAEmptyList_WhenCallingIteratorNextOnEnd_ShouldThrowException() {
        SaxList<Integer> newList = new SaxList<>();
        Iterator<Integer> iterator = newList.iterator();
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    void GivenAList_WhenCheckingIterator_ConfirmChangesAreCorrect() {
        // iterate through entire list, last check should return false because its at the end
        Iterator<String> iterator = list.iterator();
        assertTrue(iterator.hasNext());
        assertEquals("2", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("23", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("a", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("dd", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("7a", iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void GivenAList_WhenGettingIndexOfFirstElementWithInvalidElement_ThenShouldThrowException() {
        assertThrows(ElementNotFoundException.class, () -> list.getIndexOfElement("65"));
    }

    @Test
    void GivenAList_WhenGettingIndexOfFirstElement_ConfirmChangesAreCorrect() {
        assertEquals(0, list.getIndexOfElement("2"));
    }

    @Test
    void GivenAList_WhenGettingIndexOfLastElement_ConfirmChangesAreCorrect() {
        assertEquals(2, list.getIndexOfElement("a"));
    }

    @Test
    void GivenAList_WhenGettingIndexOfElement_ConfirmChangesAreCorrect() {
        assertEquals(4, list.getIndexOfElement("7a"));
    }

    @Test
    void GivenANewList_WhenSorting_ThenShouldBeSorted() {
        SaxList<Integer> newList = new SaxList<>();
        //sort
        newList.sort(Comparator.naturalOrder());

        assertTrue(newList.isSorted());
    }

    @Test
    void GivenANewListWithOneItem_WhenSorting_ThenShouldBeSorted() {
        SaxList<Integer> newList = new SaxList<>();
        newList.addElement(2);
        //sort
        newList.sort(Comparator.naturalOrder());

        assertTrue(newList.isSorted());
    }

    @Test
    void GivenANewList_WhenSorting_ConfirmChangesAreCorrect() {
        SaxList<Integer> newList = new SaxList<>();
        newList.addElement(2);
        newList.addElement(7);
        newList.addElement(1);
        newList.addElement(3);

        assertFalse(newList.isSorted());
        assertEquals("[2, 7, 1, 3]",  newList.toString());

        //sort
        newList.sort(Comparator.naturalOrder());

        assertTrue(newList.isSorted());
        assertEquals("[1, 2, 3, 7]",  newList.toString());
    }
}
