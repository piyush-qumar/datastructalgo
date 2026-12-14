package Graph;

public class GraphUsage {
    public static void main(String[] args) {
        Graph g = new Graph(5);
        g.addUndirectedEdge(0, 1);
        g.addUndirectedEdge(0, 2);
        g.addUndirectedEdge(1, 3);
        g.addEdge(2, 4); // directed edge 2 -> 4

        System.out.println(g);
        System.out.println("Neighbors of 0: " + g.neighbors(0));
        System.out.println("Neighbors of 2: " + g.neighbors(2));
    }
}

