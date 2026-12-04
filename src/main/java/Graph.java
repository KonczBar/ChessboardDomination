import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * AI disclosure: the initial version of this file was generated with Claude Sonnet 5.5
 */

/**
 * An undirected graph implemented as an adjacency list.
 * Vertices are numbered 0 to size - 1. The size is fixed at construction.
 */
public class Graph {

    private final int size;
    private final List<List<Integer>> adjacencyList;

    /**
     * Creates a graph with the given number of vertices and no edges.
     *
     * @param size the number of vertices (must be non-negative)
     * @throws IllegalArgumentException if size is negative
     */
    public Graph(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Size must be non-negative: " + size);
        }
        this.size = size;
        this.adjacencyList = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    /**
     * Adds an undirected edge between two vertices.
     *
     * @param u first vertex
     * @param v second vertex
     * @throws IndexOutOfBoundsException if either vertex is outside 0..size-1
     */
    public void addEdge(int u, int v) {
        checkVertex(u);
        checkVertex(v);
        adjacencyList.get(u).add(v);
        if (u != v) { // avoid listing a self-loop twice
            adjacencyList.get(v).add(u);
        }
    }

    /** Returns an unmodifiable view of the neighbors of the given vertex. */
    public List<Integer> getNeighbors(int vertex) {
        checkVertex(vertex);
        return Collections.unmodifiableList(adjacencyList.get(vertex));
    }

    /** Returns the number of vertices in the graph. */
    public int size() {
        return size;
    }

    private void checkVertex(int vertex) {
        if (vertex < 0 || vertex >= size) {
            throw new IndexOutOfBoundsException(
                    "Vertex " + vertex + " is out of range [0, " + (size - 1) + "]");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(i).append(" -> ").append(adjacencyList.get(i)).append('\n');
        }
        return sb.toString();
    }
}