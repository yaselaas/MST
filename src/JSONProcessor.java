import java.util.*;
import java.io.*;

public class SimpleJSONProcessor {

    public static List<Graph> readGraphsFromJSON(String filename) {
        System.out.println("Using built-in test graphs (JSON reading disabled)");
        return createTestGraphs();
    }

    public static void writeResultsToJSON(String filename, List<Graph> graphs,
                                          List<MSTResult> primResults,
                                          List<MSTResult> kruskalResults) {
        System.out.println("JSON output disabled - results printed to console");

        // Выводим результаты в консоль в формате CSV
        System.out.println("\n=== RESULTS SUMMARY ===");
        System.out.println("Graph,Vertices,Edges,PrimCost,KruskalCost,PrimTime,KruskalTime,PrimOps,KruskalOps,SameCost");

        for (int i = 0; i < graphs.size(); i++) {
            Graph graph = graphs.get(i);
            MSTResult prim = primResults.get(i);
            MSTResult kruskal = kruskalResults.get(i);

            System.out.printf("Graph%d,%d,%d,%d,%d,%d,%d,%d,%d,%b%n",
                    i + 1, graph.getVertices(), graph.getEdges().size(),
                    prim.getTotalCost(), kruskal.getTotalCost(),
                    prim.getExecutionTime(), kruskal.getExecutionTime(),
                    prim.getOperations(), kruskal.getOperations(),
                    prim.getTotalCost() == kruskal.getTotalCost()
            );
        }
    }

    private static List<Graph> createTestGraphs() {
        List<Graph> graphs = new ArrayList<>();

        // Small graphs
        Graph graph1 = new Graph(4);
        graph1.addEdge(0, 1, 1); graph1.addEdge(0, 2, 3);
        graph1.addEdge(1, 2, 2); graph1.addEdge(1, 3, 4);
        graph1.addEdge(2, 3, 5);
        graphs.add(graph1);

        Graph graph2 = new Graph(6);
        graph2.addEdge(0, 1, 4); graph2.addEdge(0, 2, 1);
        graph2.addEdge(1, 2, 2); graph2.addEdge(1, 3, 5);
        graph2.addEdge(2, 3, 8); graph2.addEdge(2, 4, 10);
        graph2.addEdge(3, 4, 2); graph2.addEdge(3, 5, 6);
        graph2.addEdge(4, 5, 3);
        graphs.add(graph2);

        // Medium graph
        Graph graph3 = new Graph(10);
        graph3.addEdge(0, 1, 2); graph3.addEdge(0, 2, 3);
        graph3.addEdge(1, 3, 1); graph3.addEdge(1, 4, 4);
        graph3.addEdge(2, 3, 5); graph3.addEdge(2, 5, 2);
        graph3.addEdge(3, 4, 3); graph3.addEdge(3, 6, 6);
        graph3.addEdge(4, 7, 4); graph3.addEdge(5, 6, 1);
        graph3.addEdge(5, 7, 3); graph3.addEdge(6, 8, 2);
        graph3.addEdge(6, 9, 5); graph3.addEdge(7, 8, 4);
        graph3.addEdge(7, 9, 3); graph3.addEdge(8, 9, 1);
        graphs.add(graph3);

        return graphs;
    }
}