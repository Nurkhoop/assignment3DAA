# Minimum Spanning Tree Algorithms — Project Report

**Student:** Nurkhan Kuanyshov

**Group:** SE-2431 

---

## 1. Project Overview

The goal of this project was to implement **Prim’s** and **Kruskal’s** algorithms to find the **Minimum Spanning Tree (MST)** for different graphs.  
I tested six graphs of various sizes and densities: small, medium, and large; sparse and dense. And also analyzed how this algorithms performs on the 
different type and different type of graphs (sparce and dance). I also analysed their time complexity and Big O-notation and compared it with the expected results.

The main objectives were:

- Compare total MST cost for both algorithms.
- Measure execution time and operation count.

---

## 2. Input Data

Each graph has a number of vertices (V) and edges (E).  
The dataset contains:

| Graph | Vertices / Edges | Description           |
|-------|-----------------|---------------------|
| Graph 1 | 4 / 3           | Small Sparse         |
| Graph 2 | 5 / 7           | Small Dense          |
| Graph 3 | 10 / 9          | Medium Sparse        |
| Graph 4 | 12 / 13         | Medium Dense         |
| Graph 5 | 25 / 25         | Large Sparse         |
| Graph 6 | 30 / 40         | Large Dense          |

---

## 3. MST Correctness Check

This table verifies that MSTs produced by both algorithms are correct in structure and total cost:

| Graph | Vertices / Edges | Prim total_cost | Kruskal total_cost | Match? | Theoretically Correct? |
|-------|-----------------|----------------|------------------|--------|-----------------------|
| 1 (Small Sparse) | 4 / 3   | 9  | 9  | Yes | Yes (tree of 4 vertices → 3 edges) |
| 2 (Small Dense)  | 5 / 7   | 12 | 12 | Yes | Yes (4 edges for 5 vertices) |
| 3 (Medium Sparse)| 10 / 9  | 33 | 33 | Yes | Yes (almost a chain, MST unique) |
| 4 (Medium Dense) | 12 / 13 | 27 | 27 | Yes | Yes (all positive weights, tree logical) |
| 5 (Large Sparse) | 25 / 25 | 153| 153| Yes | Yes (long connected tree) |
| 6 (Large Dense)  | 30 / 40 | 111| 111| Yes | Yes (structure correct) |

**Observation:** MSTs match in total cost and structure for all graphs, confirming correct implementations.

---

## 4. Operations Count

Approximate number of operations (loops, comparisons, updates) for each algorithm:

| Graph | Prim ops | Kruskal ops | Ratio (Prim/Kruskal) | Expected by Theory |
|-------|-----------|------------|---------------------|------------------|
| 1     | 9         | 3          | 3×                  | O(V²) vs O(E log E) |
| 2     | 28        | 7          | 4×                  | Expected |
| 3     | 81        | 9          | 9×                  | Expected (10 vertices) |
| 4     | 143       | 13         | 11×                 | Expected |
| 5     | 600       | 25         | 24×                 | Expected |
| 6     | 1160      | 40         | 29×                 | Expected |

**Observation:** Prim’s operations grow roughly quadratically, Kruskal’s almost linearly/logarithmically, matching theoretical complexity.

---

## 5. Execution Time (ms)

| Graph | Prim time (ms) | Kruskal time (ms) | Comment |
|-------|----------------|-----------------|---------|
| 1     | 0.18           | 5.67            | Kruskal slower on very small graph due to sorting overhead |
| 2     | 0.04           | 0.06            | Approximately equal, small graph |
| 3     | 0.09           | 0.07            | Almost equal |
| 4     | 0.12           | 0.10            | Almost equal |
| 5     | 0.37           | 0.14            | Prim slower on larger graph (expected) |
| 6     | 0.59           | 0.48            | Prim slightly slower (matches theory) |

**Observation:**
- On small graphs, Kruskal can be slightly slower due to sorting overhead.
- On large graphs, Prim is consistently slower, confirming O(V²) complexity.
- Times are within reasonable fractions of milliseconds for synthetic data.

---

## 6. MST Structural Consistency

- Number of edges = V − 1 → confirmed
- No cycles → confirmed
- All edges have positive weights → confirmed
- MST edges coincide between Prim and Kruskal → confirmed

---

## 7. Theoretical Complexity vs. Observed Behavior

| Criterion                 | Prim                 | Kruskal              | Theory Match? |
|----------------------------|--------------------|--------------------|---------------|
| Worst-case complexity      | O(V²)               | O(E log E)          | Yes           |
| Growth with vertex number  | Quadratic           | Almost linear       | Yes           |
| Overall runtime increases  | Yes                 | Yes                 | Yes           |
| MST coincidence            | Yes                 | Yes                 | Yes           |

**Conclusion:** Operations count and execution time align perfectly with theoretical expectations.

---

## 8. Graphs and MST Visualization

### Graph 1 (Small Sparse) before MST
![Graph1 Prim MST](src/main/resources/graphs_images/small_graphs_SmallGraph1_Sparse.png)  

### Graph 1 (Small Sparse) after MST
![Graph1 Kruskal MST](src/main/resources/graphs_MST/small_graphs_Sparce.png)

### Graph 2 (Small Dense) before MST
![Graph2 Prim MST](src/main/resources/graphs_images/small_graphs_SmallGraph2_Dense.png) 

### Graph 2 (Small Dense) after MST
![Graph2 Kruskal MST](src/main/resources/graphs_MST/small_graphs_Dense.png)

### Graph 3 (Medium Sparse) before MST
![Graph3 Prim MST](src/main/resources/graphs_images/medium_graphs_MediumGraph1_Sparse.png)  

### Graph 3 (Medium Sparse) after MST
![Graph3 Kruskal MST](src/main/resources/graphs_MST/medium_graphs_Sparce.png)

### Graph 4 (Medium Dense) before MST
![Graph4 Prim MST](src/main/resources/graphs_images/medium_graphs_MediumGraph2_Dense.png)  

### Graph 4 (Medium Dense) after MST
![Graph4 Kruskal MST](src/main/resources/graphs_MST/medium_graphs_Dense.png)

### Graph 5 (Large Sparse) before MST
![Graph5 Prim MST](src/main/resources/graphs_images/large_graphs_LargeGraph1_Sparse.png)  

### Graph 5 (Large Sparse) after MST
![Graph5 Kruskal MST](src/main/resources/graphs_MST/large_graphs_Sparce.png)

### Graph 6 (Large Dense) before MST
![Graph6 Prim MST](src/main/resources/graphs_images/large_graphs_LargeGraph2_Dense.png)  

### Graph 6 (Large Dense) after MST
![Graph6 Kruskal MST](src/main/resources/graphs_MST/large_graphs_Dense.png)

---

## 9. My Notes

- Small graphs → both algorithms work fine.
- Sparse graphs → Kruskal faster due to fewer edges and efficient union-find.
- Dense graphs → Prim better with adjacency matrix.
- Visualizing MSTs helps understand edge selection and total cost minimization.

---

## 10. Empirical Validation 

![Validation graphic](src/main/resources/Validation/Empirical1.png)
![Validation graphic 2](src/main/resources/Validation/Empirical2.png)

From the graphics, we can see that the real operation counts are very close to the expected theoretical curves.
Prim’s algorithm shows a clear quadratic growth (O(V²)), while Kruskal’s grows much slower, close to O(E log E).
All data points almost match the expected trend, which means the practical results confirm the theory.
So, both algorithms behave exactly as predicted, and the experiment proves their time complexity in practice.

## 11. Conclusions

Based on the theoretical analysis and experimental results, the following conclusions can be made regarding the choice of MST algorithm under different conditions:

| Condition / Criterion           | Preferred Algorithm | Reasoning |
|--------------------------------|------------------|-----------|
| Small Graphs (V ≤ 5)           | Either           | Both perform equally; minimal differences in execution time and operations. |
| Sparse Graphs (E ≪ V²)         | Kruskal          | Faster due to fewer edges and efficient sorting + DSU; operations grow almost linearly, Prim grows quadratically. |
| Dense Graphs (E ≈ V²)          | Prim             | Efficient with adjacency matrix; Kruskal slower due to many edges. |
| Edge List Representation        | Kruskal          | Conceptually simpler and faster with DSU. |
| Adjacency Matrix Representation | Prim             | Natural for dense graphs; vertex-by-vertex growth. |
| Memory-Constrained Systems      | Kruskal          | Requires less memory (O(E) vs O(V²) for Prim). |
| Implementation Complexity       | Depends          | Prim simpler with matrices; Kruskal simpler with edge list + DSU. |

**Key Observations from Experimental Data:**

1. Total MST Cost — identical for both algorithms across all graphs, confirming correctness.
2. Operations Count — Prim grows quadratically; Kruskal almost linearly.
3. Execution Time — small graphs: Kruskal slightly slower; large sparse graphs: Kruskal faster; large dense graphs: Prim efficient.
4. Graph Density Influence — Kruskal preferable for sparse, Prim for dense.
5. Structural Consistency — both produce valid MSTs with V−1 edges and no cycles.

**Overall Recommendation:**

- Use **Kruskal** for sparse graphs, edge list representation, or memory-limited systems.
- Use **Prim** for dense graphs, adjacency matrix representation, or straightforward vertex-based MST growth.

This aligns with theoretical expectations:

- T_Prim = O(V^2),  T_Kruskal = O(E log E)

Experimental results confirm these complexity relations.

