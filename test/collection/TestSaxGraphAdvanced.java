package collection;

import nl.saxion.cds.collection.SaxGraph;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestSaxGraphAdvanced {
    static private SaxGraph<String> saxDijkstraGraph;
    static private SaxGraph<String> saxPrimKruskalGraph;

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

    @Test
    void WhenSolvingMCST_ConfirmCorrectResults() {
        var mcst = saxPrimKruskalGraph.minimumCostSpanningTree();
        System.out.println(mcst.graphViz("PrimKruskalSolved")); //print the mcst to verify at https://dreampuf.github.io/GraphvizOnline
        assertEquals(37, mcst.getTotalWeight());
    }
}
