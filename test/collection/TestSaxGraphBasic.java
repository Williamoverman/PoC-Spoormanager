package collection;

import nl.saxion.cds.collection.SaxGraph;
import nl.saxion.cds.collection.SaxHashMap;
import nl.saxion.cds.collection.SaxList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void givenAGraph_whenCallingDepthFirstTraversal_ConfirmResultsAreCorrect() {
        SaxList<SaxGraph<String>.DirectedEdge> allpaths = simpleTestGraph.depthFirstTraversal("A");
        assertEquals(6, allpaths.getSize());
        System.out.println(allpaths);

        SaxHashMap<String, Boolean> visited = new SaxHashMap<>();
        visited.put("A", true);

        for (SaxGraph<String>.DirectedEdge edge : allpaths) {
            if (!visited.containsKey(edge.to()))
                visited.put(edge.to(), true);
        }

        assertEquals(7, visited.getSize());
    }

    @Test
    public void givenANewGraph_whenCallingDepthFirstTraversal_ThenShouldThrowException() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        assertThrows(IllegalArgumentException.class, () -> newGraph.depthFirstTraversal("A"));
    }

    @Test
    public void givenAGraph_whenCallingDepthFirstTraversalWithNullStartValue_ThenShouldThrowException() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        assertThrows(IllegalArgumentException.class, () -> newGraph.depthFirstTraversal(null));
    }

    @Test
    public void givenAGraph_whenCallingDepthFirstTraversalWithDisconnectedGraph_ConfirmChangesAreCorrect() {
        simpleTestGraph.addEdgeBidirectional("Z", "X", 1);
        simpleTestGraph.addEdgeBidirectional("Z", "Y", 1);
        simpleTestGraph.addEdgeBidirectional("Y", "X", 1);

        SaxList<SaxGraph<String>.DirectedEdge> allPaths = simpleTestGraph.depthFirstTraversal("Z");
        assertEquals(2, allPaths.getSize());

        SaxHashMap<String, Boolean> visited = new SaxHashMap<>();
        visited.put("Z", true);

        for (SaxGraph<String>.DirectedEdge edge : allPaths) {
            if (!visited.containsKey(edge.to()))
                visited.put(edge.to(), true);
        }

        assertEquals(3, visited.getSize());
    }

    @Test
    public void givenANewGraph_whenCallingDepthFirstTraversalWithSingleNode_ShouldBeEmpty() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        newGraph.addEdgeBidirectional("A", "A", 1);

        SaxList<SaxGraph<String>.DirectedEdge> allPaths = newGraph.depthFirstTraversal("A");
        assertEquals(0, allPaths.getSize());
    }

    @Test
    public void givenAGraph_whenCallingDepthFirstSearch_ConfirmResultsAreCorrect() {
        SaxList<SaxGraph<String>.DirectedEdge> allPaths = simpleTestGraph.depthFirstSearch("A", "F");
        assertEquals(2, allPaths.getSize());
        assertEquals("[A -> B ( 1.0 ), B -> F ( 1.0 )]", allPaths.toString());

        allPaths = simpleTestGraph.depthFirstSearch("G", "E");
        assertEquals(3, allPaths.getSize());
        assertEquals("[G -> C ( 1.0 ), C -> A ( 1.0 ), A -> E ( 1.0 )]", allPaths.toString());
    }

    @Test
    public void givenANewGraph_whenCallingDepthFirstSearch_ThenShouldThrowException() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        assertThrows(IllegalArgumentException.class, () -> newGraph.depthFirstSearch("A", "B"));
    }

    @Test
    public void givenAGraph_whenCallingDepthFirstSearchWithNullStartValue_ThenShouldThrowException() {
        SaxGraph<String> newGraph = new SaxGraph<>();
        assertThrows(IllegalArgumentException.class, () -> newGraph.depthFirstSearch(null, null));
    }

    @Test
    public void givenAGraph_whenCallingGetDepthFirstSearchWithNullEndValue_ConfirmResultsAreCorrect() {
        SaxList<SaxGraph<String>.DirectedEdge> allPaths = simpleTestGraph.depthFirstSearch("A", null);
        // this is just the depth first traversal test again
        assertEquals(6, allPaths.getSize());
        System.out.println(allPaths);

        SaxHashMap<String, Boolean> visited = new SaxHashMap<>();
        visited.put("A", true);

        for (SaxGraph<String>.DirectedEdge edge : allPaths) {
            if (!visited.containsKey(edge.to()))
                visited.put(edge.to(), true);
        }

        assertEquals(7, visited.getSize());
    }

    @Test
    public void givenAGraph_whenCallingGetTotalWeight_ConfirmResultsAreCorrect() {
        // since its bidirectional its 7 x 2
        assertEquals(14, simpleTestGraph.getTotalWeight());

        simpleTestGraph.addEdgeBidirectional("F", "D", 4);
        assertEquals(22, simpleTestGraph.getTotalWeight());
    }

    @Test
    public void givenAGraph_whenCallingGetEdges_ConfirmResultsAreCorrect() {
        SaxList<SaxGraph<String>.DirectedEdge> allEdges = simpleTestGraph.getEdges();
        // bidirectional again so its 7 edges x 2
        assertEquals(14, allEdges.getSize());

        simpleTestGraph.addEdgeBidirectional("F", "D", 1);
        allEdges = simpleTestGraph.getEdges();
        assertEquals(16, allEdges.getSize());
    }

    @Test
    void givenAGraph_whenClearing_ConfirmResultsAreCorrect() {
        simpleTestGraph.clear();
        assertEquals(0, simpleTestGraph.getTotalWeight());
    }

    @Test
    void givenAGraph_whenIteratingThroughIt_ConfirmResultsAreCorrect() {
        Iterator<String> iterator = simpleTestGraph.iterator();

        assertTrue(iterator.hasNext());
        assertEquals("A", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("B", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("C", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("D", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("E", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("F", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("G", iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void givenAGraph_whenGettingEdgesFromNode_ConfirmResultsAreCorrect() {
        SaxList<SaxGraph<String>.DirectedEdge> allEdges = simpleTestGraph.getEdges("A");

        assertEquals(3, allEdges.getSize());
    }

    @Test
    void givenAGraph_whenToString_ConfirmResultsAreCorrect() {
        assertEquals("[A, B, C, D, E, F, G]", simpleTestGraph.toString());
    }

    @Test
    void givenAGraph_whenAddingNullEdge_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> simpleTestGraph.addEdge(null, null, 0));
    }
}
