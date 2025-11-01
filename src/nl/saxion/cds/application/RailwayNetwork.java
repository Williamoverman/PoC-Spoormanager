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

    /**
     * loads stations from csv file and registers them in graph
     * @param file path to csv
     */
    private void loadStations(String file) {
        StationReader reader = new StationReader(file);
        SaxList<Station> stations = reader.readAll();

        for (Station station : stations) {
            stationByCode.put(station.code(), station);
            allStations.addElement(station);
            graph.addEdge(station, station, 0);
        }
    }

    /**
     * loads tracks from csv file and registers them in graph
     * @param file path to csv
     */
    private void loadTracks(String file) {
        TracksReader reader = new TracksReader(file);
        SaxList<Track> tracks = reader.readAll();

        for (Track track : tracks) {
            Station from = stationByCode.get(track.from());
            Station to = stationByCode.get(track.to());
            graph.addEdge(from, to, track.cost());
        }
    }

    /**
     * searches for stations whhich names start with the given parameter
     * @param query the search string
     * @return a list of matching results
     */
    public SaxList<Station> searchStations(String query) {
        SaxList<Station> result = new SaxList<>();
        String lowerQuery = query.toLowerCase();

        for (Station station : allStations) {
            if (station.name().toLowerCase().startsWith(lowerQuery))
                result.addElement(station);
        }
        return result;
    }

    /**
     * gets station by unique code
     * @param code station code
     * @return station
     */
    public Station getStationByCode(String code) {
        return stationByCode.get(code);
    }

    /**
     * gets the shortest path between two stations using my a*
     * @param from starting station
     * @param to end station
     * @return list of edges forming the shortest path
     */
    public SaxList<SaxGraph<Station>.DirectedEdge> shortestPath(Station from, Station to) {
        return graph.shortestPathAStar(from, to, Station.HAVERSINE_ESTIMATOR);
    }

    /**
     * finds a roundtrip that visits all given stations and returns to start
     * @param stations list of stations to visit
     * @return queue of path segments
     */
    public SaxQueue<SaxList<SaxGraph<Station>.DirectedEdge>> roundTrip(SaxList<Station> stations) {
        return graph.roundTrip(stations);
    }

    /**
     * gets the MCST of the entire network
     * @return graph representing mcst
     */
    public SaxGraph<Station> minimumCostSpanningTree() {
        return graph.minimumCostSpanningTree();
    }

    /**
     * gets all stations
     * @return list of station
     */
    public SaxList<Station> getAllStations() {
        return allStations;
    }

    /**
     * calculates total length of a given path
     * @param path list of directed edges
     * @return total distance
     */
    public double getPathLength(SaxList<SaxGraph<Station>.DirectedEdge> path) {
        double total = 0.0;
        for (SaxGraph<Station>.DirectedEdge edge : path) {
            total += edge.weight();
        }
        return total;
    }
}
