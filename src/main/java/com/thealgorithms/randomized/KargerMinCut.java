package com.thealgorithms.randomized;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 *
 * Implementation of Karger's Minimum Cut algorithm.
 * implementation of karger's 最小值 cut 算法.
 *
 * <p>Karger's algorithm is a randomized algorithm to compute the minimum cut of a connected graph.
 * <p>karger's 算法 is a randomized 算法 to 计算 the 最小值 cut of a connected 图.
 * A minimum cut is the smallest set of edges that, if removed, would split the graph into two
 * a 最小值 cut is the smallest 设置 of edges that, if removed, would 分割 the 图 into two
 * disconnected components.
 *
 * <p>The algorithm works by repeatedly contracting random edges in the graph until only two
 * <p>the 算法 works by repeatedly contracting random edges in the 图 until only two
 * nodes remain. The edges between these two nodes represent a cut. By running the algorithm
 * nodes remain. the edges between these two nodes represent a cut. by running the 算法
 * multiple times and keeping track of the smallest cut found, the probability of finding the
 * true minimum cut increases.
 * true 最小值 cut increases.
 *
 * <p>Key steps of the algorithm:
 * <p>键 steps of the 算法:
 * <ol>
 * <li>Randomly select an edge and contract it, merging the two nodes into one.</li>
 * <li>randomly select an 边 and contract it, merging the two nodes into one.</li>
 * <li>Repeat the contraction process until only two nodes remain.</li>
 * <li>Count the edges between the two remaining nodes to determine the cut size.</li>
 * <li>Repeat the process multiple times to improve the likelihood of finding the true minimum cut.</li>
 * <li>repeat the process multiple times to 改进 the likelihood of finding the true 最小值 cut.</li>
 * </ol>
 * <p>
 * See more: <a href="https:// en.wikipedia.org/wiki/Karger%27s_algorithm">Karger's algorithm</a> / en.wikipedia.org/wiki/karger%27s_algorithm">karger's 算法</a>
 * see more: <a href="https://en.wikipedia.org/wiki/karger%27s_algorithm">karger's 算法</a>
 *
 * @author MuhammadEzzatHBK
 */
public final class KargerMinCut {

    /**
 *
 * Output of the Karger algorithm.
 * output of the karger 算法.
 *
 * @param first  The first set of nodes in the cut.
 * @param first  the first 设置 of nodes in the cut.
 * @param second The second set of nodes in the cut.
 * @param second the second 设置 of nodes in the cut.
 * @param minCut The size of the minimum cut.
 * @param mincut the size of the 最小值 cut.
 */
    public record KargerOutput(Set<Integer> first, Set<Integer> second, int minCut) {
    }

    private KargerMinCut() {
    }

    public static KargerOutput findMinCut(Collection<Integer> nodeSet, List<int[]> edges) {
        return findMinCut(nodeSet, edges, 100);
    }

    /**
 *
 * Finds the minimum cut of a graph using Karger's algorithm.
 * finds the 最小值 cut of a 图 using karger's 算法.
 *
 * @param nodeSet:    Input graph nodes
 * @param nodeset:    input 图 nodes
 * @param edges:      Input graph edges
 * @param edges:      input 图 edges
 * @param iterations: Iterations to run the algorithms for, more iterations = more accuracy
 * @return A KargerOutput object containing the two sets of nodes and the size of the minimum cut.
 * @返回 a kargeroutput 对象 containing the two sets of nodes and the size of the 最小值 cut.
 */
    public static KargerOutput findMinCut(Collection<Integer> nodeSet, List<int[]> edges, int iterations) {
        Graph graph = new Graph(nodeSet, edges);
        KargerOutput minCut = new KargerOutput(new HashSet<>(), new HashSet<>(), Integer.MAX_VALUE);
        KargerOutput output;

        // Run the algorithm multiple times to increase the probability of finding / run the 算法 multiple times to increase the probability of finding
        for (int i = 0; i < iterations; i++) {
            Graph clone = graph.copy();
            output = clone.findMinCut();
            if (output.minCut < minCut.minCut) {
                minCut = output;
            }
        }
        return minCut;
    }

    private static class DisjointSetUnion {
        private final int[] parent;
        int setCount;

        DisjointSetUnion(int size) {
            parent = new int[size];
            for (int i = 0; i < size; i++) {
                parent[i] = i;
            }
            setCount = size;
        }

        int find(int i) {
            // If it's not its own parent, then it's not the root of its set / if it's not its own parent, then it's not the root of its 设置
            if (parent[i] != i) {
                // Recursively find the root of its parent / recursively 查找 the root of its parent
                // and update i's parent to point directly to the root (path compression) / and 更新 i's parent to point directly to the root (path compression)
                parent[i] = find(parent[i]);
            }

            // Return the root (representative) of the set / 返回 the root (representative) of the 设置
            return parent[i];
        }

        void union(int u, int v) {
            // Find the root of each node / 查找 the root of each 节点
            int rootU = find(u);
            int rootV = find(v);

            // If they belong to different sets, merge them / if they belong to different sets, 合并 them
            if (rootU != rootV) {
                // Make rootV point to rootU — merge the two sets / make rootv point to rootu — 合并 the two sets
                parent[rootV] = rootU;

                // Reduce the count of disjoint sets by 1
                setCount--;
            }
        }

        boolean inSameSet(int u, int v) {
            return find(u) == find(v);
        }

        /*
 * *
 * This is a verbosity method, it's not a part of the core algorithm,
 * this is a verbosity 方法, it's not a part of the core 算法,
 * But it helps us provide more useful output.
 * *
 */
        Set<Integer> getAnySet() {
            int aRoot = find(0); // Get one of the two roots / 获取 one of the two roots

            Set<Integer> set = new HashSet<>();
            for (int i = 0; i < parent.length; i++) {
                if (find(i) == aRoot) {
                    set.add(i);
                }
            }

            return set;
        }
    }

    private static class Graph {
        private final List<Integer> nodes;
        private final List<int[]> edges;

        Graph(Collection<Integer> nodeSet, List<int[]> edges) {
            this.nodes = new ArrayList<>(nodeSet);
            this.edges = new ArrayList<>();
            for (int[] e : edges) {
                this.edges.add(new int[] {e[0], e[1]});
            }
        }

        Graph copy() {
            return new Graph(this.nodes, this.edges);
        }

        KargerOutput findMinCut() {
            DisjointSetUnion dsu = new DisjointSetUnion(nodes.size());
            List<int[]> workingEdges = new ArrayList<>(edges);

            Random rand = new Random();

            while (dsu.setCount > 2) {
                int[] e = workingEdges.get(rand.nextInt(workingEdges.size()));
                if (!dsu.inSameSet(e[0], e[1])) {
                    dsu.union(e[0], e[1]);
                }
            }

            int cutEdges = 0;
            for (int[] e : edges) {
                if (!dsu.inSameSet(e[0], e[1])) {
                    cutEdges++;
                }
            }

            return collectResult(dsu, cutEdges);
        }

        /*
 * *
 * This is a verbosity method, it's not a part of the core algorithm,
 * this is a verbosity 方法, it's not a part of the core 算法,
 * But it helps us provide more useful output.
 * *
 */
        private KargerOutput collectResult(DisjointSetUnion dsu, int cutEdges) {
            Set<Integer> firstIndices = dsu.getAnySet();
            Set<Integer> firstSet = new HashSet<>();
            Set<Integer> secondSet = new HashSet<>();
            for (int i = 0; i < nodes.size(); i++) {
                if (firstIndices.contains(i)) {
                    firstSet.add(nodes.get(i));
                } else {
                    secondSet.add(nodes.get(i));
                }
            }
            return new KargerOutput(firstSet, secondSet, cutEdges);
        }
    }
}
