import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        List<Graph> graphs = Utils.readGraphs("src/main/resources/assignment_3_input.json");
        List<JsonObject> results = new ArrayList<>();

        for (Graph g : graphs) {
            Result prim = PrimAlgorithm.run(g);
            Result kruskal = KruskalAlgorithm.run(g);

            JsonObject res = new JsonObject();
            res.addProperty("graph_id", g.graphId);

            JsonObject stats = new JsonObject();
            stats.addProperty("vertices", g.vertices.size());
            stats.addProperty("edges", g.edges.size());
            res.add("input_stats", stats);

            res.add("prim", makeResult(prim));
            res.add("kruskal", makeResult(kruskal));
            results.add(res);
        }
        Utils.writeResults(results);
        System.out.println("Results saved to output/output.json");
    }

    static JsonObject makeResult(Result r) {
        JsonObject o = new JsonObject();
        JsonArray arr = new JsonArray();
        for (Edge e : r.mstEdges) {
            JsonObject eObj = new JsonObject();
            eObj.addProperty("from", e.from);
            eObj.addProperty("to", e.to);
            eObj.addProperty("weight", e.weight);
            arr.add(eObj);
        }
        o.add("mst_edges", arr);
        o.addProperty("total_cost", r.totalCost);
        o.addProperty("operations_count", r.operationsCount);
        o.addProperty("execution_time_ms", r.executionTimeMs);
        return o;
    }
}
