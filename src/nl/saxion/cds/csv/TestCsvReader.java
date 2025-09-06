package nl.saxion.cds.csv;

import nl.saxion.cds.collection.SaxList;

public class TestCsvReader<T> implements CsvSource<T> {
    private final SaxList<T> data;

    public TestCsvReader(SaxList<T> data) {
        this.data = data;
    }

    @Override
    public SaxList<T> readAll() {
        return data;
    }
}
