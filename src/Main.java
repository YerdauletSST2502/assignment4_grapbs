public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        Vertex<String> almaty = new Vertex<>("Almaty");
        Vertex<String> astana = new Vertex<>("Astana");
        Vertex<String> shymkent = new Vertex<>("Shymkent");
        Vertex<String> karaganda = new Vertex<>("Karaganda");
        Vertex<String> aktobe = new Vertex<>("Aktobe");

        graph.addVertex(almaty);
        graph.addVertex(astana);
        graph.addVertex(shymkent);
        graph.addVertex(karaganda);
        graph.addVertex(aktobe);

        graph.addEdge(almaty, astana, 2.1);
        graph.addEdge(almaty, shymkent, 7.2);
        graph.addEdge(astana, karaganda, 3.5);
        graph.addEdge(shymkent, aktobe, 4.4);
        graph.addEdge(karaganda, aktobe, 1.8);
        graph.addEdge(astana, shymkent, 3.9);

        Search<String> bfs = new BreadthFirstSearch<>(graph, almaty);
        System.out.println("Breadth-first path from Almaty to Aktobe:");
        System.out.println(formatPath(bfs.getPath(aktobe)));

        Search<String> dijkstra = new DijkstraSearch<>(graph, almaty);
        System.out.println("Shortest weighted path from Almaty to Aktobe:");
        System.out.println(formatPath(dijkstra.getPath(aktobe)));
    }

    private static String formatPath(Iterable<Vertex<String>> path) {
        StringBuilder result = new StringBuilder();

        for (Vertex<String> vertex : path) {
            if (result.length() > 0) {
                result.append(" -> ");
            }
            result.append(vertex);
        }

        return result.toString();
    }
}
