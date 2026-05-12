public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph =
                new WeightedGraph<>(true);

        Vertex<String> a = new Vertex<>("A");
        Vertex<String> b = new Vertex<>("B");
        Vertex<String> c = new Vertex<>("C");
        Vertex<String> d = new Vertex<>("D");

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);

        graph.addEdge(a, b, 5);
        graph.addEdge(a, c, 2);
        graph.addEdge(b, d, 1);
        graph.addEdge(c, d, 7);

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>(a);

        System.out.println("BFS Results:");
        System.out.println("Path to B: " + bfs.hasPathTo(b));
        System.out.println("Path to D: " + bfs.hasPathTo(d));

        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>(a);

        System.out.println("\nDijkstra Results:");
        System.out.println("Distance to B: "
                + dijkstra.getDistance(b));

        System.out.println("Distance to C: "
                + dijkstra.getDistance(c));

        System.out.println("Distance to D: "
                + dijkstra.getDistance(d));
    }
}