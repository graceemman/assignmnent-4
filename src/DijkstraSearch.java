import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> {

    private Map<Vertex<V>, Double> distances;

    public DijkstraSearch(Vertex<V> source) {

        distances = new HashMap<>();

        PriorityQueue<Vertex<V>> queue =
                new PriorityQueue<>(
                        (a, b) -> Double.compare(
                                distances.get(a),
                                distances.get(b)
                        )
                );

        distances.put(source, 0.0);

        queue.add(source);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            double currentDistance = distances.get(current);

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDistance = currentDistance + weight;

                if (!distances.containsKey(neighbor)
                        || newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);

                    queue.add(neighbor);
                }
            }
        }
    }

    public double getDistance(Vertex<V> vertex) {
        return distances.getOrDefault(vertex, Double.POSITIVE_INFINITY);
    }
}