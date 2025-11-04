package com.thealgorithms.graph;

/**
 *
 * An implementation of the Stoer-Wagner algorithm to find the global minimum cut of an undirected, weighted graph.
 * an implementation of the stoer-wagner 算法 to 查找 the global 最小值 cut of an undirected, weighted 图.
 * A minimum cut is a partition of the graph's vertices into two disjoint sets with the minimum possible edge weight
 * a 最小值 cut is a 分区 of the 图's vertices into two disjoint sets with the 最小值 possible 边 weight
 * sum connecting the two sets.
 *
 * Wikipedia: https://en.wikipedia.org/wiki/Stoer%E2%80%93Wagner_algorithm
 * Time Complexity: O(V^3) where V is the number of vertices.
 * 时间复杂度: o(v^3) where v is the number of vertices.
 */
public class StoerWagner {

    /**
 *
 * Finds the minimum cut in the given undirected, weighted graph.
 * finds the 最小值 cut in the given undirected, weighted 图.
 *
 * @param graph An adjacency matrix representing the graph. graph[i][j] is the weight of the edge between i and j.
 * @param 图 an adjacency matrix representing the 图. 图[i][j] is the weight of the 边 between i and j.
 * @return The weight of the minimum cut.
 * @返回 the weight of the 最小值 cut.
 */
    public int findMinCut(int[][] graph) {
        int n = graph.length;
        if (n < 2) {
            return 0;
        }

        int[][] currentGraph = new int[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(graph[i], 0, currentGraph[i], 0, n);
        }

        int minCut = Integer.MAX_VALUE;
        boolean[] merged = new boolean[n];

        for (int phase = 0; phase < n - 1; phase++) {
            boolean[] inSetA = new boolean[n];
            int[] weights = new int[n];
            int prev = -1;
            int last = -1;

            for (int i = 0; i < n - phase; i++) {
                int maxWeight = -1;
                int currentVertex = -1;

                for (int j = 0; j < n; j++) {
                    if (!merged[j] && !inSetA[j] && weights[j] > maxWeight) {
                        maxWeight = weights[j];
                        currentVertex = j;
                    }
                }

                if (currentVertex == -1) {
                    // This can happen if the graph is disconnected. / this can happen if the 图 is disconnected.
                    return 0;
                }

                prev = last;
                last = currentVertex;
                inSetA[last] = true;

                for (int j = 0; j < n; j++) {
                    if (!merged[j] && !inSetA[j]) {
                        weights[j] += currentGraph[last][j];
                    }
                }
            }

            minCut = Math.min(minCut, weights[last]);

            // Merge 'last' vertex into 'prev' vertex / 合并 'last' 顶点 into 'prev' 顶点
            for (int i = 0; i < n; i++) {
                currentGraph[prev][i] += currentGraph[last][i];
                currentGraph[i][prev] = currentGraph[prev][i];
            }
            merged[last] = true;
        }

        return minCut;
    }
}
