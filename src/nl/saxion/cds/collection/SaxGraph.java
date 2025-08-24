package nl.saxion.cds.collection;

import java.util.Iterator;

/**
 * A directed, weighted graph data structure with nodes and edges. The graph CAN be disconnected.
 *
 * @param <V> type of the nodes in the graph
 */
public class SaxGraph<V> implements SaxCollection<V> {

    @Override
    public String toString() {
        return defaultToString(); // Or do we want more info, like connected vertices and preferably weights?
    }

    /**
     * Determines the number of nodes
     *
     * @return number of nodes
     */
    @Override
    public int getSize() {
        // TODO: implement method
        return 0;
    }

    @Override
    public void clear() {
        // TODO: implement method
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        // TODO: implement method
        return "";
    }

    /**
     * Gets a list of edges from the given node.
     *
     * @param element the element of the node the edges originate from
     * @return a list of edges which originate from the node with the given element
     */
    public SaxList<DirectedEdge> getEdges(V element) {
        // TODO: implement method
        return null;
    }

    @Override
    public Iterator<V> iterator() {
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                // TODO: implement method
                return false;
            }

            @Override
            public V next() {
                // TODO: implement method
                throw new IndexOutOfBoundsException();
            }
        };
    }

    /**
     * Add two edges (see addEdge()), effectively connecting from and to in both directions.
     *
     * @param fromValue originating node element
     * @param toValue   connected node element
     * @param weight    weight of the edge
     * @throws IllegalArgumentException if fromValue or toValue is null
     */
    public void addEdgeBidirectional(V fromValue, V toValue, double weight) throws IllegalArgumentException {
        // TODO: implement method
    }

    /**
     * Add an edge between two nodes (with given elements) with the given weight.
     * If a node based on fromValue or toValue does not exist, it is automatically added to the graph.
     * <br/><i>Edges are always directed (and always have a weight) i.e. are NOT bidirectional</i>,
     * so adding an edge means that there will only be an edge between from to node, NOT vice versa.
     *
     * @param fromValue originating node element
     * @param toValue   connected node element
     * @param weight    weight of the edge
     * @throws IllegalArgumentException if fromValue or toValue is null
     */
    public void addEdge(V fromValue, V toValue, double weight) throws IllegalArgumentException {
        // TODO: implement method
        throw new IllegalArgumentException();
    }

    /**
     * @return the total weight of (ALL) edges of the graph
     */
    public double getTotalWeight() {
        // TODO: implement method
        return 0.0;
    }

    /**
     * Execute the Dijkstra algorithm; determine the shortest paths from the start node to all other nodes.
     * Results in a graph where all paths from every node lead to the start node.
     * Edges are NOT bidirectional.
     *
     * @param startNode the node to start searching from
     * @return a new graph which only contains the edges which comprise all shortest paths to the start node
     * @throws IllegalArgumentException if startNode is null or not part of the graph
     */
    public SaxGraph<V> shortestPathsDijkstra(V startNode) throws IllegalArgumentException {
        // TODO: implement method
        throw new IllegalArgumentException();
    }

    /**
     * Do a depth first traversal though the graph.
     *
     * @param startNode node to start searching
     * @return the list of edges
     * @throws IllegalArgumentException if startNode is null
     */
    public SaxList<SaxGraph<V>.DirectedEdge> depthFirstTraversal(V startNode) throws IllegalArgumentException {
        // TODO: implement method
        throw new IllegalArgumentException();
    }

    /**
     * Do a depth first search though the graph.
     *
     * @param startNode node to start searching
     * @param endNode   node to stop searching or null if all nodes must be returned
     * @return the list of edges
     * @throws IllegalArgumentException if startNode is null or startNode or endNode are not part of this graph
     */
    public SaxList<SaxGraph<V>.DirectedEdge> depthFirstSearch(V startNode, V endNode) throws IllegalArgumentException {
        // TODO: implement method
        throw new IllegalArgumentException();
    }

    /**
     * Return a list of all edges.
     *
     * @return all edges in this graph
     */
    public SaxList<SaxGraph<V>.DirectedEdge> getEdges() {
        // TODO: implement method
        return null;
    }

    /**
     * Determine the minimal cost (total weight) of edges which are necessary to connect all nodes.
     * A disconnected graph will still be disconnected, but all edges will be examined;
     * the algorithm must therefore be run on each sub graph.
     *
     * @return the MCST graph (a copy)
     */
    public SaxGraph<V> minimumCostSpanningTree() {
        // TODO: implement method
        return null;
    }

    /**
     * Determine the minimal trip length of a tour of all nodes.
     *
     * @param nodes nodes to visit
     * @return a list of routes (a list of all edges which comprise a single route) which form the whole trip
     */
    public SaxQueue<SaxList<SaxGraph<V>.DirectedEdge>> roundTrip(SaxList<V> nodes) {
        // TODO: implement method
        return null;
    }

    /**
     * Execute the A* algorithm to determine the shortest path from startNode to endNode.
     *
     * @param startNode the node to start searching
     * @param endNode   the target node
     * @param estimator a (handler) function to estimate the distance (weight) between two nodes or null if no estimator
     * @return a list of edges (from start to end) which comprise the shortest path from startNode to endNode. An empty list will be returned if no path can be found
     * @throws IllegalArgumentException if any parameter is null
     */
    public SaxList<SaxGraph<V>.DirectedEdge> shortestPathAStar(V startNode, V endNode, Estimator<V> estimator) throws IllegalArgumentException {
        // TODO: implement method
        throw new IllegalArgumentException();
    }

    @FunctionalInterface
    public interface Estimator<T> {
        double estimate(T current, T target);
    }

    /**
     * A directed edge in the graph.
     */
    public final class DirectedEdge {
        /**
         * @param from   from node
         * @param to     to node
         * @param weight weight
         */
        DirectedEdge(V from, V to, double weight) {
            // TODO: implement method
        }

        public int compare(DirectedEdge o2) {
            // TODO: implement method
            return 0;
        }

        public V from() {
            // TODO: implement method
            return null;
        }

        public V to() {
            // TODO: implement method
            return null;
        }

        public double weight() {
            // TODO: implement method
            return 0.0;
        }

        @Override
        public String toString() {
            // TODO: implement method
            return "";
        }
    }
}
