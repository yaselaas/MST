import java.util.*;

public class KruskalsAlgorithm {
    private int operations;
    private long executionTime;

    public MSTResult findMST(Graph graph) {
        operations = 0;
        long startTime = System.nanoTime();

        List<Edge> edges = new ArrayList<>(graph.getEdges());
        Collections.sort(edges);
        operations += edges.size();

        int vertices = graph.getVertices();
        int[] parent = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            parent[i] = i;
        }

        List<Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;
        int edgesUsed = 0;

        for (Edge edge : edges) {
            if (edgesUsed == vertices - 1) break;

            int root1 = find(parent, edge.getSource());
            int root2 = find(parent, edge.getDestination());
            operations += 2;

            if (root1 != root2) {
                mstEdges.add(edge);
                totalCost += edge.getWeight();
                union(parent, root1, root2);
                edgesUsed++;
                operations += 3;
            }
        }

        executionTime = (System.nanoTime() - startTime) / 1000000;
        return new MSTResult(mstEdges, totalCost, operations, executionTime);
    }

    private int find(int[] parent, int vertex) {
        if (parent[vertex] != vertex) {
            parent[vertex] = find(parent, parent[vertex]);
            operations++;
        }
        return parent[vertex];
    }

    private void union(int[] parent, int x, int y) {
        parent[x] = y;
        operations++;
    }
}