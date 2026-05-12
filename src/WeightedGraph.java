import java.util.ArrayList;
import java.util.List;

public class WeightedGraph<V> {

    private List<Vertex<V>> vertices;
    private boolean undirected;

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
        vertices = new ArrayList<>();
    }

    public void addVertex(Vertex<V> vertex) {
        vertices.add(vertex);
    }

    public void addEdge(Vertex<V> source, Vertex<V> destination, double weight) {

        source.addAdjacentVertex(destination, weight);

        if (undirected) {
            destination.addAdjacentVertex(source, weight);
        }
    }

    public List<Vertex<V>> getVertices() {
        return vertices;
    }
}