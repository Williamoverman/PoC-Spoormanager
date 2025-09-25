package collection;

import nl.saxion.cds.collection.SaxHashMap;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.collection.exceptions.DuplicateKeyException;
import nl.saxion.cds.collection.exceptions.KeyNotFoundException;
import nl.saxion.cds.collection.exceptions.NullNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

public class TestSaxHashMap {
    private SaxHashMap<Integer, String> testMap;

    @BeforeEach
    void createTestHashMap() {
        testMap = new SaxHashMap<>(11);
        testMap.put(44, "forty-four");
        testMap.put(15, "fifteen");
        testMap.put(28, "twenty-eight");
        testMap.put(41, "forty-one");
        testMap.put(19, "nineteen");
        testMap.put(32, "thirty-two");
        testMap.put(54, "fifty-four");
    }

    @Test
    void GivenANewHashMapWithCapacity_WhenCallingGetSize_ThenReturnTheNumberOfElements() {
        SaxHashMap<Integer, String> newMap = new SaxHashMap<>(2);
        assertNotNull(newMap);
        assertEquals(0, newMap.getSize());
    }

    @Test
    void GivenANewHashMapWithoutCapacity_WhenCallingGetSize_ThenReturnTheNumberOfElements() {
        SaxHashMap<Integer, String> newMap = new SaxHashMap<>();
        assertNotNull(newMap);
        assertEquals(0, newMap.getSize());
    }

    @Test
    void GivenAHashMap_WhenCallingGetSize_ConfirmChangesAreCorrect() {
        assertEquals(7, testMap.getSize());
    }

    @Test
    void GivenAHashMap_WhenCallingClear_ConfirmChangesAreCorrect() {
        testMap.clear();
        assertEquals(0, testMap.getSize());
    }

    @Test
    void GivenAHashMap_WhenCallingToString_ConfirmChangesAreCorrect() {
        assertTrue(testMap.toString().contains("forty-four"));
        assertTrue(testMap.toString().contains("fifteen"));
        assertTrue(testMap.toString().contains("twenty-eight"));
        assertTrue(testMap.toString().contains("forty-one"));
        assertTrue(testMap.toString().contains("nineteen"));
        assertTrue(testMap.toString().contains("thirty-two"));
        assertTrue(testMap.toString().contains("fifty-four"));
    }

    @Test
    void GivenAHashMap_WhenCallingContainsKey_ThenShouldReturnTrue() {
        assertTrue(testMap.containsKey(19));
        assertTrue(testMap.containsKey(15));
        assertTrue(testMap.containsKey(41));
    }

    @Test
    void GivenAHashMap_WhenCallingContainsKey_ThenShouldReturnFalse() {
        assertFalse(testMap.containsKey(20));
        assertFalse(testMap.containsKey(21235));
        assertFalse(testMap.containsKey(22));
    }

    @Test
    void GivenAHashMap_WhenCallingGetOnInvalidKey_ThenShouldThrowException() {
        assertThrows(KeyNotFoundException.class, () -> testMap.get(5252));
        assertThrows(KeyNotFoundException.class, () -> testMap.get(20));
        assertThrows(KeyNotFoundException.class, () -> testMap.get(1));
    }

    @Test
    void GivenAHashMap_WhenCallingGet_ThenShouldReturnCorrectElement() {
        assertEquals("nineteen", testMap.get(19));
        assertEquals("forty-one", testMap.get(41));
        assertEquals("twenty-eight", testMap.get(28));
    }

    @Test
    void GivenAHashMap_WhenCallingPutWithDuplicateKey_ThenShouldThrowException() {
        assertThrows(DuplicateKeyException.class, () -> testMap.put(19, "test"));
    }

    @Test
    void GivenAHashMap_WhenCallingPut_ThenShouldAddNewItemPair() {
        testMap.put(20, "test");
        assertEquals("test", testMap.get(20));
        assertEquals(8, testMap.getSize());
    }

    @Test
    void GivenANewHashMap_WhenPuttingNullKey_ThenShouldThrowException() {
        SaxHashMap<Integer, String> newMap = new SaxHashMap<>();
        assertThrows(NullNotAllowedException.class, () -> newMap.put(null, null));
        assertEquals(0, newMap.getSize());
    }

    @Test
    void GivenAHashMap_WhenCallingRemoveWithInvalidKey_ThenShouldThrowException() {
        assertThrows(KeyNotFoundException.class, () -> testMap.remove(2352));
        assertThrows(KeyNotFoundException.class, () -> testMap.remove(20));
        assertEquals(7, testMap.getSize());
    }

    @Test
    void GivenAHashMap_WhenCallingRemove_ThenElementShouldBeRemoved() {
        assertEquals("nineteen", testMap.remove(19));
        assertEquals(6, testMap.getSize());
        assertThrows(KeyNotFoundException.class, () -> testMap.get(19));
    }

    @Test
    void GivenANewHashMap_WhenCallingRemoveWithHashCollision_ConfirmChangesAreCorrect() {
        SaxHashMap<Integer, String> newMap = new SaxHashMap<>();

        newMap.put(33, "thirty-three");
        newMap.put(22, "twenty-two"); // this one collides with 33
        newMap.put(49, "fourty-nine"); // this one also collides with 33 and 22

        assertEquals(3, newMap.getSize());
        assertEquals("thirty-three", newMap.remove(33));
        assertEquals(2, newMap.getSize());
        assertEquals("fourty-nine", newMap.get(49));
        assertEquals("twenty-two", newMap.get(22));
        assertThrows(KeyNotFoundException.class, () -> newMap.get(33));
    }

    @Test
    void GivenAHashMap_WhenCallingGetKeys_ConfirmChangesAreCorrect() {
        SaxList<Integer> result;
        result = testMap.getKeys();

        assertTrue(result.contains(44));
        assertTrue(result.contains(15));
        assertTrue(result.contains(28));
        assertTrue(result.contains(41));
        assertTrue(result.contains(19));
        assertTrue(result.contains(32));
        assertTrue(result.contains(54));
    }

    @Test
    void GivenANewHashMap_WhenCallingGetKeys_ThenShouldReturnNoKeys() {
        SaxHashMap<Integer, String> newMap = new SaxHashMap<>(2);
        SaxList<Integer> result;
        result = newMap.getKeys();

        assertEquals(0, result.getSize());
    }

    @Test
    void GivenANewHashMap_WhenHashCollisionsHappen_ConfirmChangesAreCorrect() {
        SaxHashMap<Integer, String> newMap = new SaxHashMap<>();

        newMap.put(22, "twenty-two");
        newMap.put(33, "thirty-three"); // this one collides with 22

        assertEquals("twenty-two", newMap.get(22));
        assertEquals("thirty-three", newMap.get(33));
    }

    @Test
    void GivenAHashMap_WhenIteratingThroughList_ConfirmChangesAreCorrect() {
        Iterator<String> iterator = testMap.iterator();
        SaxList<String> values = new SaxList<>();

        while (iterator.hasNext()) {
            values.addElement(iterator.next());
        }

        assertEquals(7, values.getSize());

        assertTrue(values.contains("forty-four"));
        assertTrue(values.contains("fifteen"));
        assertTrue(values.contains("twenty-eight"));
        assertTrue(values.contains("forty-one"));
        assertTrue(values.contains("nineteen"));
        assertTrue(values.contains("thirty-two"));
        assertTrue(values.contains("fifty-four"));
    }

    @Test
    void GivenANewHashMap_WhenIteratingThroughMap_ThenShouldThrowException() {
        SaxHashMap<Integer, String> newMap = new SaxHashMap<>();
        Iterator<String> iterator = newMap.iterator();

        assertThrows(IndexOutOfBoundsException.class, iterator::next);
    }
}
