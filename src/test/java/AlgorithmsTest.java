import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class AlgorithmsTest {

    // ---------- A. CORRECTNESS TESTS ----------

    @Test
    void testMSTCostIdentical() {
        Graph g = new Graph();
        g.graphId = 1;
        g.vertices = Arrays.asList("A", "B", "C", "D", "E");

        g.edges.add(new Edge("A", "B", 1));
        g.edges.add(new Edge("B", "C", 2));
        g.edges.add(new Edge("A", "C", 3));
        g.edges.add(new Edge("C", "D", 4));
        g.edges.add(new Edge("D", "E", 5));
        g.edges.add(new Edge("B", "E", 6));

        Result prim = PrimAlgorithm.run(g);
        Result kruskal = KruskalAlgorithm.run(g);

        assertEquals(prim.totalCost, kruskal.totalCost, "MST cost must be identical");
        assertEquals(g.vertices.size() - 1, prim.mstEdges.size(), "Prim MST must have V−1 edges");
        assertEquals(g.vertices.size() - 1, kruskal.mstEdges.size(), "Kruskal MST must have V−1 edges");

        assertTrue(isAcyclic(prim.mstEdges, g.vertices), "Prim MST must be acyclic");
        assertTrue(isAcyclic(kruskal.mstEdges, g.vertices), "Kruskal MST must be acyclic");
    }

    @Test
    void testDisconnectedGraphHandled() {
        Graph g = new Graph();
        g.graphId = 2;
        g.vertices = Arrays.asList("A", "B", "C");
        g.edges.add(new Edge("A", "B", 3)); // C is disconnected

        Result prim = PrimAlgorithm.run(g);
        Result kruskal = KruskalAlgorithm.run(g);

        assertTrue(prim.mstEdges.size() < g.vertices.size() - 1);
        assertTrue(kruskal.mstEdges.size() < g.vertices.size() - 1);
    }

    // ---------- B. PERFORMANCE & CONSISTENCY TESTS ----------

    @Test
    void testPerformanceAndReproducibility() {
        Graph g = new Graph();
        g.graphId = 3;
        g.vertices = Arrays.asList("A", "B", "C", "D");
        g.edges.add(new Edge("A", "B", 1));
        g.edges.add(new Edge("B", "C", 2));
        g.edges.add(new Edge("C", "D", 3));
        g.edges.add(new Edge("A", "D", 4));

        Result firstRun = KruskalAlgorithm.run(g);
        Result secondRun = KruskalAlgorithm.run(g);

        assertTrue(firstRun.executionTimeMs >= 0);
        assertTrue(secondRun.executionTimeMs >= 0);
        assertTrue(firstRun.operationsCount >= 0);
        assertTrue(secondRun.operationsCount >= 0);
        assertEquals(firstRun.totalCost, secondRun.totalCost, "Results must be reproducible");
    }

    // ---------- Helper ----------

    private boolean isAcyclic(List<Edge> edges, List<String> vertices) {
        Map<String, String> parent = new HashMap<>();
        for (String v : vertices) parent.put(v, v);

        java.util.function.Function<String, String> find = new java.util.function.Function<String, String>() {
            public String apply(String v) {
                if (!parent.get(v).equals(v))
                    parent.put(v, this.apply(parent.get(v)));
                return parent.get(v);
            }
        };

        for (Edge e : edges) {
            String root1 = find.apply(e.from);
            String root2 = find.apply(e.to);
            if (root1.equals(root2)) return false;
            parent.put(root2, root1);
        }
        return true;
    }
}

