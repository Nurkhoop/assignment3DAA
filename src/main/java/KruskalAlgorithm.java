import java.util.*;

public class KruskalAlgorithm {
    static class DSU {
        Map<String, String> parent = new HashMap<>();

        public String find(String v) {
            if (!parent.get(v).equals(v))
                parent.put(v, find(parent.get(v)));
            return parent.get(v);
        }

        public void union(String a, String b) {
            a = find(a);
            b = find(b);
            if (!a.equals(b)) parent.put(b, a);
        }
    }

    public static Result run(Graph g) {
        long start = System.nanoTime();
        int operations = 0;

        List<Edge> edges = new ArrayList<>(g.edges);
        edges.sort(Comparator.comparingInt(e -> e.weight));

        DSU dsu = new DSU();
        for (String v : g.vertices) dsu.parent.put(v, v);

        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;

        for (Edge e : edges) {
            operations++;
            if (!dsu.find(e.from).equals(dsu.find(e.to))) {
                dsu.union(e.from, e.to);
                mst.add(e);
                totalCost += e.weight;
            }
        }

        double time = (System.nanoTime() - start) / 1_000_000.0;
        return new Result(mst, totalCost, operations, time);
    }
}
