package collection;

import nl.saxion.cds.collection.SaxArrayList;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.collection.exceptions.ElementNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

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
}
