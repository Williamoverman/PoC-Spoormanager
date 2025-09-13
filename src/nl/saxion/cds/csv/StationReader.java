package nl.saxion.cds.csv;

import nl.saxion.cds.application.Coordinate;
import nl.saxion.cds.application.Station;
import nl.saxion.cds.application.enums.StationType;
import nl.saxion.cds.collection.SaxList;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StationReader implements CsvSource<Station> {
    private final String fileName;

    public StationReader(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public SaxList<Station> readAll() {
        SaxList<Station> stations = new SaxList<>();

        try {
            Scanner scanner = new Scanner(new File(this.fileName));
            scanner.nextLine();

            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");
                Coordinate coordinate = new Coordinate(
                    parts[1],
                    Double.parseDouble(parts[3]),
                    Double.parseDouble(parts[4])
                );

                Station station = new Station(
                    parts[0],
                    parts[1],
                    //StationType.fromString(parts[2]),
                    parts[2],
                    coordinate
                );

                stations.addElement(station);
            }
        }
        catch (FileNotFoundException _) {

        }

        return stations;
    }
}
