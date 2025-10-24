import java.util.*;

public class PrimsAlgorithm {
    private int operations;
    private long executionTime;

    public MSTResult findMST(Graph graph) {
        operations = 0;
        long startTime = System.nanoTime();

        int vertices = graph.getVertices();
        boolean[] visited = new boolean[vertices];
        List<Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        visited[0] = true;
        operations++;

        for (Edge edge : graph.getAdjacencyList().get(0)) {
            pq.add(edge);
            operations++;
        }

        while (!pq.isEmpty() && mstEdges.size() < vertices - 1) {
            Edge edge = pq.poll();
            operations++;

            int nextVertex = -1;
            if (visited[edge.getSource()] && !visited[edge.getDestination()]) {
                nextVertex = edge.getDestination();
            } else if (!visited[edge.getSource()] && visited[edge.getDestination()]) {
                nextVertex = edge.getSource();
            }

            if (nextVertex != -1) {
                visited[nextVertex] = true;
                mstEdges.add(edge);
                totalCost += edge.getWeight();
                operations += 2;

                for (Edge nextEdge : graph.getAdjacencyList().get(nextVertex)) {
                    if (!visited[nextEdge.getDestination()] || !visited[nextEdge.getSource()]) {
                        pq.add(nextEdge);
                        operations++;
                    }
                }
            }
        }

        executionTime = (System.nanoTime() - startTime) / 1000000;
        return new MSTResult(mstEdges, totalCost, operations, executionTime);
    }
}