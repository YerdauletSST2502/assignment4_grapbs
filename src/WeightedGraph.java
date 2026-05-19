import java.util.*;

public class WeightedGraph<V> {
    private Map<Vertex<V>, List<Vertex<V>>> map = new HashMap<>();

    public void addVertex(Vertex<V> vertex) {
        map.putIfAbsent(vertex, new ArrayList<>());
    }

    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        addVertex(source);
        addVertex(dest);
        map.get(source).add(dest);
        source.addAdjacentVertex(dest, weight);
    }

    public Map<Vertex<V>, List<Vertex<V>>> getMap() {
        return map;
    }
}
