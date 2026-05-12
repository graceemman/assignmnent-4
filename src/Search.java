import java.util.HashSet;
import java.util.Set;

public class Search<V> {

    protected Set<Vertex<V>> marked;

    public Search() {
        marked = new HashSet<>();
    }

    public boolean hasPathTo(Vertex<V> vertex) {
        return marked.contains(vertex);
    }
}