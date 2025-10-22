import java.util.*;

public class PrimAlgorithm {
    public static Result run(Graph g) {
        long start = System.nanoTime();

        Set<String> visited = new HashSet<>();
        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;
        int operations = 0;

        visited.add(g.vertices.get(0));

        while (visited.size() < g.vertices.size()) {
            Edge minEdge = null;
            int minWeight = Integer.MAX_VALUE;

            for (Edge e : g.edges) {
                operations++;
                if (visited.contains(e.from) && !visited.contains(e.to) && e.weight < minWeight) {
                    minEdge = e;
                    minWeight = e.weight;
                }
                if (visited.contains(e.to) && !visited.contains(e.from) && e.weight < minWeight) {
                    minEdge = new Edge(e.to, e.from, e.weight);
                    minWeight = e.weight;
                }
            }

            if (minEdge == null) break;
            mst.add(minEdge);
            visited.add(minEdge.to);
            totalCost += minEdge.weight;
        }

        double time = (System.nanoTime() - start) / 1_000_000.0;
        return new Result(mst, totalCost, operations, time);
    }
}
