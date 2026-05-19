import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private final Map<Vertex<V>, Double> distances;

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> start) {
        super(start);
        distances = new HashMap<>();
        dijkstra(graph);
    }

    private void dijkstra(WeightedGraph<V> graph) {
        for (Vertex<V> vertex : graph.getMap().keySet()) {
            distances.put(vertex, Double.MAX_VALUE);
        }
        distances.put(start, 0.0);

        PriorityQueue<Vertex<V>> priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(distances::get));
        priorityQueue.add(start);

        while (!priorityQueue.isEmpty()) {
            Vertex<V> current = priorityQueue.poll();

            if (visited.contains(current)) {
                continue;
            }

            visited.add(current);

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();
                double newDistance = distances.get(current) + weight;

                if (newDistance < distances.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distances.put(neighbor, newDistance);
                    parentMap.put(neighbor, current);
                    priorityQueue.add(neighbor);
                }
            }
        }
    }

    @Override
    public List<Vertex<V>> getPath(Vertex<V> destination) {
        LinkedList<Vertex<V>> path = new LinkedList<>();

        if (!distances.containsKey(destination) || distances.get(destination) == Double.MAX_VALUE) {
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
