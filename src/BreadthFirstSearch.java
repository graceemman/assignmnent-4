import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<V> extends Search<V> {

    public BreadthFirstSearch(Vertex<V> source) {

        Queue<Vertex<V>> queue = new LinkedList<>();

        marked.add(source);
        queue.add(source);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            for (Vertex<V> neighbor : current.getAdjacentVertices().keySet()) {

                if (!marked.contains(neighbor)) {
                    marked.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }
}