import java.util.LinkedList;
import java.util.List;

public class DepthFirstSearch<V> extends Search<V> {
    public DepthFirstSearch(WeightedGraph<V> graph, Vertex<V> start) {
        super(start);
        dfs(graph, start);
    }

    private void dfs(WeightedGraph<V> graph, Vertex<V> current) {
        visited.add(current);

        for (Vertex<V> neighbor : graph.getMap().get(current)) {
            if (!visited.contains(neighbor)) {
                parentMap.put(neighbor, current);
                dfs(graph, neighbor);
            }
        }
    }

    @Override
    public List<Vertex<V>> getPath(Vertex<V> destination) {
        LinkedList<Vertex<V>> path = new LinkedList<>();

        if (!visited.contains(destination)) {
            return path;
        }

        for (Vertex<V> current = destination; current != null; current = parentMap.get(current)) {
            path.addFirst(current);
            if (current.equals(start)) {
                break;
            }
        }

        return path;
    }
}
