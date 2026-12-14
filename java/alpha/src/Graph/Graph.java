package Graph;

import java.util.*;

/**
 * Lightweight adjacency-list Graph class for practicing graph algorithms (BFS/DFS).
 * - Nodes are 0..n-1
 * - Directed by default; use addUndirectedEdge for undirected graphs
 */
public class Graph {
    private final int n;
    private final List<List<Integer>> adj;

    public Graph(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        this.n = n;
        adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
    }

    public int size() {
        return n;
    }

    private void checkNode(int u) {
        if (u < 0 || u >= n) throw new IndexOutOfBoundsException("node out of range: " + u);
    }

    /**
     * Add a directed edge u -> v
     */
    public void addEdge(int u, int v) {
        checkNode(u);
        checkNode(v);
        adj.get(u).add(v);
    }

    /**
     * Add an undirected edge u <-> v
     */
    public void addUndirectedEdge(int u, int v) {
        addEdge(u, v);
        addEdge(v, u);
    }

    /**
     * Return an unmodifiable view of neighbors of node u
     */
    public List<Integer> neighbors(int u) {
        checkNode(u);
        return Collections.unmodifiableList(adj.get(u));
    }

    /**
     * Clear adjacency lists
     */
    public void clear() {
        for (List<Integer> list : adj) list.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph(n=").append(n).append(")\n");
        for (int i = 0; i < n; i++) {
            sb.append(i).append(": ").append(adj.get(i)).append('\n');
        }
        return sb.toString();
    }
}

