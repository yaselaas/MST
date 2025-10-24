import java.util.*;

public class MSTSolver {
    public static void main(String[] args) {
        System.out.println("=== Minimum Spanning Tree Algorithms ===");
        
        List<Graph> graphs = JSONProcessor.readGraphsFromJSON("data/input.json");
        
        List<MSTResult> primResults = new ArrayList<>();
        List<MSTResult> kruskalResults = new ArrayList<>();
        
        for (int i = 0; i < graphs.size(); i++) {
            Graph graph = graphs.get(i);
            System.out.println("\n=== Graph " + (i + 1) + " ===");
            System.out.println("Vertices: " + graph.getVertices() + ", Edges: " + graph.getEdges().size());
            
            PrimsAlgorithm prim = new PrimsAlgorithm();
            MSTResult primResult = prim.findMST(graph);
            primResults.add(primResult);
            
            KruskalsAlgorithm kruskal = new KruskalsAlgorithm();
            MSTResult kruskalResult = kruskal.findMST(graph);
            kruskalResults.add(kruskalResult);
            
            printResults(primResult, kruskalResult);
        }
        
        createCSVReport(graphs, primResults, kruskalResults);
        System.out.println("\nProgram completed!");
    }
    
    public static void printResults(MSTResult primResult, MSTResult kruskalResult) {
        System.out.println("Prim's Algorithm:");
        System.out.println("  MST Edges: " + primResult.getMstEdges());
        System.out.println("  Total Cost: " + primResult.getTotalCost());
        System.out.println("  Operations: " + primResult.getOperations());
        System.out.println("  Time: " + primResult.getExecutionTime() + " ms");
        
        System.out.println("Kruskal's Algorithm:");
        System.out.println("  MST Edges: " + kruskalResult.getMstEdges());
        System.out.println("  Total Cost: " + kruskalResult.getTotalCost());
        System.out.println("  Operations: " + kruskalResult.getOperations());
        System.out.println("  Time: " + kruskalResult.getExecutionTime() + " ms");
        
        System.out.println("Comparison - Same cost: " + 
                          (primResult.getTotalCost() == kruskalResult.getTotalCost()));
    }
    
    public static void createCSVReport(List<Graph> graphs, List<MSTResult> primResults, 
                                      List<MSTResult> kruskalResults) {
        System.out.println("\nPERFORMANCE REPORT:");
        System.out.println("Graph,Vertices,Edges,PrimCost,KruskalCost,PrimTime,KruskalTime");
        
        for (int i = 0; i < graphs.size(); i++) {
            Graph graph = graphs.get(i);
            MSTResult prim = primResults.get(i);
            MSTResult kruskal = kruskalResults.get(i);
            
            System.out.printf("Graph%d,%d,%d,%d,%d,%d,%d%n",
                i + 1, graph.getVertices(), graph.getEdges().size(),
                prim.getTotalCost(), kruskal.getTotalCost(),
                prim.getExecutionTime(), kruskal.getExecutionTime()
            );
        }
    }
}