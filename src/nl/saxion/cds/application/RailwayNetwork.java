package nl.saxion.cds.application;

import nl.saxion.cds.collection.SaxGraph;
import nl.saxion.cds.collection.SaxHashMap;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.collection.SaxQueue;
import nl.saxion.cds.csv.StationReader;
import nl.saxion.cds.csv.TracksReader;

public class RailwayNetwork {
    private final SaxGraph<Station> graph = new SaxGraph<>();
    private final SaxHashMap<String, Station> stationByCode = new SaxHashMap<>();
    private final SaxList<Station> allStations = new SaxList<>();

    public RailwayNetwork(String stationsFile, String tracksFile) {
        loadStations(stationsFile);
        loadTracks(tracksFile);
    }

    private void loadStations(String file) {
        StationReader reader = new StationReader(file);
        SaxList<Station> stations = reader.readAll();

        for (Station station : stations) {
            stationByCode.put(station.code(), station);
            allStations.addElement(station);
            graph.addEdge(station, station, 0);
        }
    }

    private void loadTracks(String file) {
        TracksReader reader = new TracksReader(file);
        SaxList<Track> tracks = reader.readAll();

        for (Track track : tracks) {
            Station from = stationByCode.get(track.from());
            Station to = stationByCode.get(track.to());
            graph.addEdge(from, to, track.cost());
        }
    }

    public SaxList<Station> searchStations(String query) {
        SaxList<Station> result = new SaxList<>();
        String lowerQuery = query.toLowerCase();

        for (Station station : allStations) {
            if (station.name().toLowerCase().startsWith(lowerQuery))
                result.addElement(station);
        }
        return result;
    }

    public Station getStationByCode(String code) {
        return stationByCode.get(code);
    }

    public SaxList<SaxGraph<Station>.DirectedEdge> shortestPath(Station from, Station to) {
        return graph.shortestPathAStar(from, to, Station.HAVERSINE_ESTIMATOR);
    }

    public SaxQueue<SaxList<SaxGraph<Station>.DirectedEdge>> roundTrip(SaxList<Station> stations) {
        return graph.roundTrip(stations);
    }

    public SaxGraph<Station> minimumCostSpanningTree() {
        return graph.minimumCostSpanningTree();
    }

    public SaxList<Station> getAllStations() {
        return allStations;
    }

    public double getPathLength(SaxList<SaxGraph<Station>.DirectedEdge> path) {
        double total = 0.0;
        for (SaxGraph<Station>.DirectedEdge edge : path) {
            total += edge.weight();
        }
        return total;
    }
}
