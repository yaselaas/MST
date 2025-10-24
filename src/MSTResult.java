import java.util.List;

public class MSTResult {
    private List<Edge> mstEdges;
    private int totalCost;
    private int operations;
    private long executionTime;

    public MSTResult(List<Edge> mstEdges, int totalCost, int operations, long executionTime) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operations = operations;
        this.executionTime = executionTime;
    }

    public List<Edge> getMstEdges() { return mstEdges; }
    public int getTotalCost() { return totalCost; }
    public int getOperations() { return operations; }
    public long getExecutionTime() { return executionTime; }
}