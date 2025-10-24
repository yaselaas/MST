import java.util.*;

public class Graph {
    private int vertices;
    private List<Edge> edges;
    private Map<Integer, List<Edge>> adjacencyList;

    public Graph(int vertices) {
        this.vertices = vertices;
        this.edges = new ArrayList<>();
        this.adjacencyList = new HashMap<>();
        for (int i = 0; i < vertices; i++) {
            adjacencyList.put(i, new ArrayList<>());
        }
    }

    public void addEdge(int src, int dest, int weight) {
        Edge edge = new Edge(src, dest, weight);
        edges.add(edge);
        adjacencyList.get(src).add(edge);
        adjacencyList.get(dest).add(edge);
    }

    public int getVertices() { return vertices; }
    public List<Edge> getEdges() { return edges; }
    public Map<Integer, List<Edge>> getAdjacencyList() { return adjacencyList; }
}