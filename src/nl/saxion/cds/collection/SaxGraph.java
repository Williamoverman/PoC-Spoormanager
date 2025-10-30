package nl.saxion.cds.collection;

import java.util.Iterator;

/**
 * A directed, weighted graph data structure with nodes and edges. The graph CAN be disconnected.
 *
 * @param <V> type of the nodes in the graph
 */
public class SaxGraph<V> implements SaxCollection<V> {
    private final SaxHashMap<V, SaxList<DirectedEdge>> graph = new SaxHashMap<>();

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
        return graph.getSize();
    }

    @Override
    public void clear() {
        graph.clear();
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
        return graph.get(element);
    }

    @Override
    public Iterator<V> iterator() {
        return graph.getKeys().iterator();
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
        addEdge(fromValue, toValue, weight);
        addEdge(toValue, fromValue, weight);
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
        if (fromValue == null || toValue == null)
            throw new IllegalArgumentException();

        if (!graph.containsKey(fromValue))
            graph.put(fromValue, new SaxList<>());
        if (!graph.containsKey(toValue))
            graph.put(toValue, new SaxList<>());

        graph.get(fromValue).addElement(new DirectedEdge(fromValue, toValue, weight));
    }

    /**
     * @return the total weight of (ALL) edges of the graph
     */
    public double getTotalWeight() {
        double totalWeight = 0.0;
        for (SaxList<DirectedEdge> edges : graph) {
            for (DirectedEdge edge : edges) {
                totalWeight += edge.weight();
            }
        }
        return totalWeight;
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
        if (startNode == null || !graph.containsKey(startNode))
            throw new IllegalArgumentException();

        // keep track of visited
        SaxHashMap<V, Boolean> visited = new SaxHashMap<>();
        // all paths to save
        SaxList<DirectedEdge> paths = new SaxList<>();
        SaxStack<V> stack = new SaxStack<>();
        stack.push(startNode);

        while (stack.getSize() > 0) {
            V node = stack.pop();
            // check if the node is not in visited
            if (!visited.containsKey(node)) {
                visited.put(node, true);
                for (DirectedEdge edge : graph.get(node)) {
                    // only add if to node is not visited
                    if (!visited.containsKey(edge.to())) {
                        paths.addElement(edge);
                        stack.push(edge.to);
                    }
                }
            }
        }

        return paths;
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
        if (endNode == null)
            return depthFirstTraversal(startNode);

        if (startNode == null || !graph.containsKey(endNode) || !graph.containsKey(startNode))
            throw new IllegalArgumentException();

        // keep track of visited
        SaxHashMap<V, Boolean> visited = new SaxHashMap<>();
        // paths to return
        SaxList<DirectedEdge> paths = new SaxList<>();
        SaxStack<V> stack = new SaxStack<>();
        // parent tracking so we can reverse this using the endnode to get the best path
        SaxHashMap<V, V> parentsTracking = new SaxHashMap<>();
        stack.push(startNode);
        parentsTracking.put(startNode, null);

        while (stack.getSize() > 0) {
            V node = stack.pop();
            // only if node is not visited yet
            if (!visited.containsKey(node)) {
                visited.put(node, true);
                // reconstruct if we are at endnode using the parentstracking
                if (node.equals(endNode)) {
                    paths = pathReconstructor(parentsTracking, node);
                    break;
                }

                // iterate through the edges
                for (DirectedEdge edge : graph.get(node)) {
                    // only add if to node has not been visited yet
                    if (!visited.containsKey(edge.to())) {
                        stack.push(edge.to);
                        // only add parent if this to node does not have a parent yet
                        if (!parentsTracking.containsKey(edge.to()))
                            parentsTracking.put(edge.to, node);
                    }
                }
            }
        }

        return paths;
    }

    private SaxList<DirectedEdge> pathReconstructor(SaxHashMap<V, V> parentsTracked, V endNode) {
        // to not bother reversing it
        SaxStack<DirectedEdge> stack = new SaxStack<>();
        V current = endNode;

        // loop till we hit the startnode again (parent for startnode is null)
        while (parentsTracked.get(current) != null) {
            // get parent of current node
            V parent = parentsTracked.get(current);
            // iterate over edges for parent
            for (DirectedEdge edge : graph.get(parent)) {
                // add edge if to node equals current node
                if (edge.to().equals(current)) {
                    stack.push(edge);
                    break;
                }
            }

            current = parent;
        }

        // put stack in the list
        SaxList<DirectedEdge> paths = new SaxList<>();
        while (stack.getSize() > 0) {
            paths.addElement(stack.pop());
        }
        return paths;
    }

    /**
     * Return a list of all edges.
     *
     * @return all edges in this graph
     */
    public SaxList<SaxGraph<V>.DirectedEdge> getEdges() {
        SaxList<DirectedEdge> totalEdges = new SaxList<>();
        for (SaxList<DirectedEdge> edges : graph) {
            for (DirectedEdge edge : edges) {
                totalEdges.addElement(edge);
            }
        }
        return totalEdges;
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
        private final V from;
        private final V to;
        private final double weight;

        /**
         * @param from   from node
         * @param to     to node
         * @param weight weight
         */
        DirectedEdge(V from, V to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        public int compare(DirectedEdge o2) {
            return Double.compare(this.weight, o2.weight);
        }

        public V from() {
            return this.from;
        }

        public V to() {
            return this.to;
        }

        public double weight() {
            return this.weight;
        }

        @Override
        public String toString() {
            return from + " -> " + to + " ( " + weight + " )";
        }
    }
}
