public class Main {
    public static void main(String[] args) {
        Graph g = new Graph(4);
        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 1);
        g.addEdge(2, 3, 3);
        g.addEdge(1, 3, 2);

        g.dijkstra(0);
    }
}