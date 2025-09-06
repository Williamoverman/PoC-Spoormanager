package nl.saxion.cds;

import nl.saxion.cds.application.Station;
import nl.saxion.cds.application.Track;
import nl.saxion.cds.csv.CsvSource;
import nl.saxion.cds.csv.StationReader;
import nl.saxion.cds.csv.TracksReader;

public class Main {
    public static void main(String[] args) {
        CsvSource<Station> reader = new StationReader("resources/stations.csv");
        reader.readAll();

        CsvSource<Track> reader2 = new TracksReader("resources/tracks.csv");
        reader2.readAll();
    }
}
