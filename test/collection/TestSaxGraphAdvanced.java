package collection;

import nl.saxion.cds.application.Coordinate;
import nl.saxion.cds.application.Station;
import nl.saxion.cds.collection.SaxGraph;
import nl.saxion.cds.collection.SaxList;
import nl.saxion.cds.collection.SaxQueue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestSaxGraphAdvanced {
    static private SaxGraph<String> saxDijkstraGraph;
    static private SaxGraph<String> saxPrimKruskalGraph;
    static private SaxList<Station> saxStations;
    static private Station hnk;
    static private Station hn;
    static private Station ah;

    /**
     * Create the Dijkstra example graph from the Graph algorithms sheets.
     */
    @BeforeAll
    static void createDijkstraGraph() {
        saxDijkstraGraph = new SaxGraph<>();
        saxDijkstraGraph.addEdgeBidirectional("a", "b", 1);
        saxDijkstraGraph.addEdgeBidirectional("a", "c", 4);
        saxDijkstraGraph.addEdgeBidirectional("b", "c", 2);
        saxDijkstraGraph.addEdgeBidirectional("b", "d", 3);
        saxDijkstraGraph.addEdgeBidirectional("b", "e", 10);
        saxDijkstraGraph.addEdgeBidirectional("c", "d", 6);
        saxDijkstraGraph.addEdgeBidirectional("c", "g", 3);
        saxDijkstraGraph.addEdgeBidirectional("d", "e", 5);
        saxDijkstraGraph.addEdgeBidirectional("d", "g", 1);
        saxDijkstraGraph.addEdgeBidirectional("e", "f", 7);
        saxDijkstraGraph.addEdgeBidirectional("e", "g", 2);
        saxDijkstraGraph.addEdgeBidirectional("f", "g", 5);
        System.out.println(saxDijkstraGraph.graphViz("DijkstraGraph"));
    }

    /**
     * Create the Prim and Kruskal example graph from the Graph algorithms sheets.
     */
    @BeforeAll
    static void createPrimKruskalGraph() {
        saxPrimKruskalGraph = new SaxGraph<>();
        saxPrimKruskalGraph.addEdgeBidirectional("a", "b", 4);
        saxPrimKruskalGraph.addEdgeBidirectional("a", "h", 8);
        saxPrimKruskalGraph.addEdgeBidirectional("b", "c", 8);
        saxPrimKruskalGraph.addEdgeBidirectional("b", "h", 11);
        saxPrimKruskalGraph.addEdgeBidirectional("c", "d", 7);
        saxPrimKruskalGraph.addEdgeBidirectional("c", "f", 4);
        saxPrimKruskalGraph.addEdgeBidirectional("f", "e", 10);
        saxPrimKruskalGraph.addEdgeBidirectional("d", "e", 9);
        saxPrimKruskalGraph.addEdgeBidirectional("d", "f", 14);
        saxPrimKruskalGraph.addEdgeBidirectional("g", "f", 2);
        saxPrimKruskalGraph.addEdgeBidirectional("h", "g", 1);
        saxPrimKruskalGraph.addEdgeBidirectional("h", "i", 7);
        saxPrimKruskalGraph.addEdgeBidirectional("i", "c", 2);
        saxPrimKruskalGraph.addEdgeBidirectional("i", "g", 6);
        System.out.println(saxPrimKruskalGraph.graphViz("PrimKruskalGraph"));
    }

    @BeforeAll
    static void setupStations() {
        hnk = station("HNK", "Hoorn Kersenboogerd", 52.6536, 5.0856);
        hn  = station("HN",  "Hoorn",               52.6400, 5.0600);
        ah  = station("AH",  "Arnhem Centraal",     51.9850, 5.8992);

        saxStations = new SaxList<>();
        saxStations.addElement(hnk);
        saxStations.addElement(hn);
        saxStations.addElement(ah);
    }

    private static Station station(String code, String name, double lat, double lon) {
        return new Station(code, name, "stoptreinstation", new Coordinate("", lat, lon));
    }

    @Test
    void WhenRunningDijkstraFromDifferentNodes_ConfirmCorrectResults() {
        SaxGraph<String> results = saxDijkstraGraph.shortestPathsDijkstra("a");
        assertEquals(14, results.getTotalWeight());
        assertEquals(7, results.getSize());
        System.out.println(results.graphViz("Dijkstra1"));

        results = saxDijkstraGraph.shortestPathsDijkstra("d");
        assertEquals(15, results.getTotalWeight());
        assertEquals(7, results.getSize());

        System.out.println(results.graphViz("Dijkstra2"));

        results = saxDijkstraGraph.shortestPathsDijkstra("f");
        assertEquals(20, results.getTotalWeight());
        assertEquals(7, results.getSize());

        System.out.println(results.graphViz("Dijkstra3"));
    }

    @Test
    void WhenRunningDijkstraFromNodeA_ConfirmEdgesAreCorrect() {
        SaxGraph<String> results = saxDijkstraGraph.shortestPathsDijkstra("a");

        SaxList<String> expected1 = new SaxList<>();
        expected1.addElement("a -> b ( 1.0 )");
        expected1.addElement("b -> c ( 2.0 )");
        expected1.addElement("b -> d ( 3.0 )");
        expected1.addElement("d -> g ( 1.0 )");
        expected1.addElement("g -> e ( 2.0 )");
        expected1.addElement("g -> f ( 5.0 )");
        assertTrue(containsAllStrings(results.getEdges().toString(), expected1));
        System.out.println(results.graphViz("DijkstraA"));
    }

    @Test
    void WhenRunningDijkstraFromNodeD_ConfirmEdgesAreCorrect() {
        SaxGraph<String> results = saxDijkstraGraph.shortestPathsDijkstra("d");

        SaxList<String> expectedD = new SaxList<>();
        expectedD.addElement("b -> a ( 1.0 )");
        expectedD.addElement("d -> b ( 3.0 )");
        expectedD.addElement("d -> g ( 1.0 )");
        expectedD.addElement("g -> c ( 3.0 )");
        expectedD.addElement("g -> e ( 2.0 )");
        expectedD.addElement("g -> f ( 5.0 )");
        assertTrue(containsAllStrings(results.getEdges().toString(), expectedD));
        System.out.println(results.graphViz("DijkstraD"));
    }

    @Test
    void WhenRunningDijkstraFromNodeF_ConfirmEdgesAreCorrect() {
        SaxGraph<String> results = saxDijkstraGraph.shortestPathsDijkstra("f");

        SaxList<String> expectedF = new SaxList<>();
        expectedF.addElement("b -> a ( 1.0 )");
        expectedF.addElement("d -> b ( 3.0 )");
        expectedF.addElement("f -> e ( 7.0 )");
        expectedF.addElement("f -> g ( 5.0 )");
        expectedF.addElement("g -> c ( 3.0 )");
        expectedF.addElement("g -> d ( 1.0 )");
        assertTrue(containsAllStrings(results.getEdges().toString(), expectedF));
        System.out.println(results.graphViz("DijkstraF"));
    }

    private boolean containsAllStrings(String allEdgesStringified, SaxList<String> expected) {
        for (int i = 0; i < expected.getSize(); i++) {
            if (!allEdgesStringified.contains(expected.getElementAt(i)))
                return false;
        }
        return true;
    }

    @Test
    void GivenAGraph_WhenCallingDijkstraFromNullNode_ThenShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.shortestPathsDijkstra(null));
    }

    @Test
    void GivenAGraph_WhenCallingDijkstraFromNonExistingNode_ThenShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.shortestPathsDijkstra("z"));
    }

    @Test
    public void givenAGraph_whenCallingAStarFromAToF_ConfirmResultsAreCorrect() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        SaxList<SaxGraph<String>.DirectedEdge> path = saxDijkstraGraph.shortestPathAStar("a", "f", zeroEstimator);

        assertEquals(4, path.getSize());

        double totalWeight = 0;
        for (int i = 0; i < path.getSize(); i++) {
            totalWeight += path.getElementAt(i).weight();
        }
        assertEquals(10.0, totalWeight);

        System.out.println(path);
    }

    @Test
    public void givenAGraph_whenCallingAStarFromCToE_ConfirmResultsAreCorrect() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        SaxList<SaxGraph<String>.DirectedEdge> path = saxDijkstraGraph.shortestPathAStar("c", "e", zeroEstimator);

        assertEquals(2, path.getSize());
        assertEquals("c", path.getElementAt(0).from());
        assertEquals("g", path.getElementAt(0).to());
        assertEquals("g", path.getElementAt(1).from());
        assertEquals("e", path.getElementAt(1).to());

        double totalWeight = 0;
        for (int i = 0; i < path.getSize(); i++) {
            totalWeight += path.getElementAt(i).weight();
        }
        assertEquals(5.0, totalWeight);
    }

    @Test
    public void givenAGraph_whenCallingAStarFromBToG_ConfirmResultsAreCorrect() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        SaxList<SaxGraph<String>.DirectedEdge> path = saxDijkstraGraph.shortestPathAStar("b", "g", zeroEstimator);

        assertEquals(2, path.getSize());
        assertEquals("[b -> d ( 3.0 ), d -> g ( 1.0 )]", path.toString());

        double totalWeight = 0;
        for (int i = 0; i < path.getSize(); i++) {
            totalWeight += path.getElementAt(i).weight();
        }
        assertEquals(4.0, totalWeight);
    }

    @Test
    public void givenAGraph_whenCallingAStarToSameNode_ShouldReturnEmptyPath() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        SaxList<SaxGraph<String>.DirectedEdge> path = saxDijkstraGraph.shortestPathAStar("a", "a", zeroEstimator);

        assertEquals(0, path.getSize());
    }

    @Test
    public void givenAGraph_whenCallingAStarWithNullStartNode_ThenShouldThrowException() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.shortestPathAStar(null, "f", zeroEstimator));
    }

    @Test
    public void givenAGraph_whenCallingAStarWithNullEndNode_ThenShouldThrowException() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.shortestPathAStar("a", null, zeroEstimator));
    }

    @Test
    public void givenAGraph_whenCallingAStarWithNullEstimator_ThenShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.shortestPathAStar("a", "f", null));
    }

    @Test
    public void givenAGraph_whenCallingAStarWithNonExistingStartNode_ThenShouldThrowException() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.shortestPathAStar("z", "f", zeroEstimator));
    }

    @Test
    public void givenAGraph_whenCallingAStarWithNonExistingEndNode_ThenShouldThrowException() {
        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.shortestPathAStar("a", "z", zeroEstimator));
    }

    @Test
    public void givenADisconnectedGraph_whenCallingAStar_ShouldReturnEmptyList() {
        SaxGraph<String> disconnectedGraph = new SaxGraph<>();
        disconnectedGraph.addEdge("x", "y", 1);
        disconnectedGraph.addEdge("a", "b", 1);

        SaxGraph.Estimator<String> zeroEstimator = (current, target) -> 0.0;

        SaxList<SaxGraph<String>.DirectedEdge> path = disconnectedGraph.shortestPathAStar("x", "b", zeroEstimator);

        assertEquals(0, path.getSize());
    }

    @Test
    public void givenAGraph_whenCallingAStarWithBetterEstimator_ConfirmResultsAreCorrect() {
        SaxGraph.Estimator<String> simpleEstimator = (current, target) -> Math.abs(current.charAt(0) - target.charAt(0)) * 0.5;

        SaxList<SaxGraph<String>.DirectedEdge> path = saxDijkstraGraph.shortestPathAStar("a", "f", simpleEstimator);

        double totalWeight = 0;
        for (int i = 0; i < path.getSize(); i++) {
            totalWeight += path.getElementAt(i).weight();
        }
        assertEquals(10.0, totalWeight);
    }

    @Test
    public void givenAGraph_whenCallingSolvingMCST_ConfirmCorrectResults() {
        var mcst = saxPrimKruskalGraph.minimumCostSpanningTree();
        System.out.println(mcst.graphViz("PrimKruskalSolved"));

        assertEquals(37, mcst.getTotalWeight());
        assertEquals(9, mcst.getSize());

        SaxList<SaxGraph<String>.DirectedEdge> edges = mcst.getEdges();

        String edgesStr = edges.toString();
        assertTrue(edgesStr.contains("1.0"));
        assertTrue(edgesStr.contains("2.0"));
        assertTrue(edgesStr.contains("4.0"));
        assertTrue(edgesStr.contains("7.0"));
        assertTrue(edgesStr.contains("8.0"));
        assertTrue(edgesStr.contains("9.0"));
        assertEquals(8, edges.getSize());
    }

    @Test
    public void givenANewGraph_whenCallingSolvingMCST_ConfirmCorrectResults() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        newGraph.addEdgeBidirectional("a", "b", 1);
        newGraph.addEdgeBidirectional("b", "c", 2);
        newGraph.addEdgeBidirectional("a", "c", 5);

        var mcst = newGraph.minimumCostSpanningTree();

        assertEquals(3, mcst.getTotalWeight());
        assertEquals(3, mcst.getSize());

        SaxList<SaxGraph<String>.DirectedEdge> edges = mcst.getEdges();
        assertEquals(2, edges.getSize());

        // Should contain edges with weight 1 and 2, not 5 anymore
        String edgesStr = edges.toString();
        assertTrue(edgesStr.contains("1.0"));
        assertTrue(edgesStr.contains("2.0"));
        assertFalse(edgesStr.contains("5.0"));
        assertEquals(2, edges.getSize());
    }

    @Test
    public void givenATriangleGraph_whenCallingSolvingMCST_ConfirmEdgesAreCorrect() {
        SaxGraph<String> triangle = new SaxGraph<>();
        triangle.addEdgeBidirectional("x", "y", 10);
        triangle.addEdgeBidirectional("y", "z", 5);
        triangle.addEdgeBidirectional("x", "z", 3);

        var mcst = triangle.minimumCostSpanningTree();

        assertEquals(8, mcst.getTotalWeight());

        SaxList<SaxGraph<String>.DirectedEdge> edges = mcst.getEdges();
        assertEquals(2, edges.getSize());

        for (int i = 0; i < edges.getSize(); i++) {
            assertNotEquals(10.0, edges.getElementAt(i).weight());
        }

        System.out.println(mcst.graphViz("TriangleMCST"));
    }

    @Test
    public void givenALinearGraph_whenCallingSolvingMCST_ConfirmResultsAreCorrect() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        newGraph.addEdgeBidirectional("a", "b", 1);
        newGraph.addEdgeBidirectional("b", "c", 2);
        newGraph.addEdgeBidirectional("c", "d", 3);

        var mcst = newGraph.minimumCostSpanningTree();

        assertEquals(6, mcst.getTotalWeight());
        assertEquals(4, mcst.getSize());

        SaxList<SaxGraph<String>.DirectedEdge> edges = mcst.getEdges();
        assertEquals(3, edges.getSize());
    }

    @Test
    public void givenAnEmptyGraph_whenCallingSolvingMCST_ShouldReturnEmptyGraph() {
        SaxGraph<String> empty = new SaxGraph<>();

        var mcst = empty.minimumCostSpanningTree();

        assertEquals(0, mcst.getTotalWeight());
        assertEquals(0, mcst.getSize());
    }

    @Test
    public void givenANewGraph_whenCallingSolvingMCST_ConfirmOnlyConnectedComponentIsIncluded() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        newGraph.addEdgeBidirectional("a", "b", 1);
        newGraph.addEdgeBidirectional("b", "c", 2);

        newGraph.addEdgeBidirectional("x", "y", 5);
        newGraph.addEdgeBidirectional("y", "z", 3);

        var mcst = newGraph.minimumCostSpanningTree();

        assertEquals(3, mcst.getSize());

        SaxList<SaxGraph<String>.DirectedEdge> edges = mcst.getEdges();
        assertEquals(2, edges.getSize());

        double weight = mcst.getTotalWeight();
        assertTrue(weight == 3.0 || weight == 8.0);

        System.out.println(mcst.graphViz("DisconnectedMCST"));
    }

    @Test
    public void givenANewGraph_whenCallingSolvingMCST_ConfirmCorrectNumberOfEdges() {
        SaxGraph<String> newGraph = new SaxGraph<>();

        newGraph.addEdgeBidirectional("a", "b", 1);
        newGraph.addEdgeBidirectional("a", "c", 2);
        newGraph.addEdgeBidirectional("a", "d", 3);
        newGraph.addEdgeBidirectional("b", "c", 4);
        newGraph.addEdgeBidirectional("b", "d", 5);
        newGraph.addEdgeBidirectional("c", "d", 6);

        var mcst = newGraph.minimumCostSpanningTree();

        assertEquals(4, mcst.getSize());

        SaxList<SaxGraph<String>.DirectedEdge> edges = mcst.getEdges();
        assertEquals(3, edges.getSize());

        assertEquals(6, mcst.getTotalWeight());

        System.out.println(mcst.graphViz("CompleteMCST"));
    }

    @Test
    void givenAGraph_whenCallingRoundTripWithNullNodes_ThenShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> saxDijkstraGraph.roundTrip(null));
    }

    @Test
    void givenADisconnectedGraph_whenCallingRoundTrip_ThenShouldThrowException() {
        SaxGraph<Station> newGraph = new SaxGraph<>();

        newGraph.addEdge(hnk, ah, 100);
        saxStations.removeElementAt(1);
        SaxQueue<SaxList<SaxGraph.DirectedEdge>> emptyQueue = new SaxQueue<SaxList<SaxGraph.DirectedEdge>>();

        assertEquals(emptyQueue.getSize() == 0, newGraph.roundTrip(saxStations).getSize() == 0);
    }

    @Test
    void givenThreeStationsRoundTrip_whenRoundTrip_thenReturnsThreeSegments() {
        SaxGraph<Station> graph = new SaxGraph<>();

        graph.addEdgeBidirectional(hnk, ah, 120.0);
        graph.addEdgeBidirectional(ah, hn, 80.0);
        graph.addEdgeBidirectional(hn, hnk, 100.0);

        SaxList<Station> nodes = new SaxList<>();
        nodes.addElement(hnk);
        nodes.addElement(ah);
        nodes.addElement(hn);

        SaxQueue<SaxList<SaxGraph<Station>.DirectedEdge>> trip = graph.roundTrip(nodes);

        assertEquals(3, trip.getSize());

        var seg1 = trip.pop();
        assertEquals(hnk, seg1.getElementAt(0).from());
        assertEquals(ah,  seg1.getElementAt(0).to());

        var seg2 = trip.pop();
        assertEquals(ah,  seg2.getElementAt(0).from());
        assertEquals(hn, seg2.getElementAt(0).to());

        var seg3 = trip.pop();
        assertEquals(hn, seg3.getElementAt(0).from());
        assertEquals(hnk, seg3.getElementAt(0).to());
    }
}
