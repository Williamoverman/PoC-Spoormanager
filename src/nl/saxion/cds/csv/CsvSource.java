package nl.saxion.cds.csv;

import nl.saxion.cds.collection.SaxList;

public interface CsvSource<T> {
    SaxList<T> readAll(String fileName);
}
