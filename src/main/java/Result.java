import java.util.List;

public class Result {
    public List<Edge> mstEdges;
    public int totalCost;
    public int operationsCount;
    public double executionTimeMs;

    public Result(List<Edge> edges, int cost, int operations, double time) {
        this.mstEdges = edges;
        this.totalCost = cost;
        this.operationsCount = operations;
        this.executionTimeMs = time;
    }
}
