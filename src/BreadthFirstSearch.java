import java.util.*;

public class BreadthFirstSearch<V> extends Search<V> {
    public BreadthFirstSearch(WeightedGraph<V> graph, Vertex<V> start) {
        super(start);
        bfs(graph);
    }

    private void bfs(WeightedGraph<V> graph) {
        Queue<Vertex<V>> queue = new LinkedList<>();
        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            Vertex<V> current = queue.remove();

            for (Vertex<V> neighbor : graph.getMap().getOrDefault(current, Collections.emptyList())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parentMap.put(neighbor, current);
                    queue.add(neighbor);
                }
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
