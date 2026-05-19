import java.util.*;

public abstract class Search<V> {
    protected Set<Vertex<V>> visited;
    protected Map<Vertex<V>, Vertex<V>> parentMap;
    protected final Vertex<V> start;

    public Search(Vertex<V> start) {
        this.start = start;
        this.visited = new HashSet<>();
        this.parentMap = new HashMap<>();
    }

    public abstract List<Vertex<V>> getPath(Vertex<V> destination);
}
