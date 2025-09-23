package collection;

import nl.saxion.cds.collection.SaxHashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    void GivenANewHashMap_WhenCallingGetSize_ThenReturnTheNumberOfElements() {
        assertEquals(5, testMap.getSize());
    }
}
