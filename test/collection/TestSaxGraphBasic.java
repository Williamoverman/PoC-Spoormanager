package collection;

import nl.saxion.cds.collection.SaxGraph;
import org.junit.jupiter.api.BeforeEach;

public class TestSaxGraphBasic {
    private SaxGraph<String> simpleTestGraph;

    /**
     * Create the example 2 on sheet 49: Traversing Graphs (Graph basics sheets)
     */
    @BeforeEach
    void createSimpleGraph() {
        simpleTestGraph = new SaxGraph<>();

        // Added children in reverse order or else the DFS traversal differs from the sheets
        simpleTestGraph.addEdgeBidirectional("A", "E", 1);
        simpleTestGraph.addEdgeBidirectional("A", "C", 1);
        simpleTestGraph.addEdgeBidirectional("A", "B", 1);
        simpleTestGraph.addEdgeBidirectional("B", "F", 1);
        simpleTestGraph.addEdgeBidirectional("B", "D", 1);
        simpleTestGraph.addEdgeBidirectional("C", "G", 1);
        simpleTestGraph.addEdgeBidirectional("F", "E", 1);
    }
}
