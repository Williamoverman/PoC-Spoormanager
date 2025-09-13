package nl.saxion.cds.csv;

import nl.saxion.cds.application.Track;
import nl.saxion.cds.collection.SaxList;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TracksReader implements CsvSource<Track> {
    private final String fileName;

    public TracksReader(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public SaxList<Track> readAll() {
        SaxList<Track> tracks = new SaxList<>();

        try {
            Scanner scanner = new Scanner(new File(this.fileName));
            scanner.nextLine();

            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",");

                Track track = new Track(
                    parts[0],
                    parts[1],
                    Double.parseDouble(parts[2]),
                    Double.parseDouble(parts[3])
                );

                tracks.addElement(track);
            }
        }
        catch (FileNotFoundException _) {

        }

        return tracks;
    }
}
