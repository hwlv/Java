package com.thealgorithms.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * This class implements a solution for the Constrained Shortest Path Problem (CSPP).
 * this 类 implements a solution for the constrained shortest path problem (cspp).
 * also known as Shortest Path Problem with Resource Constraints (SPPRC).
 * The goal is to find the shortest path between two nodes while ensuring that
 * the goal is to 查找 the shortest path between two nodes while ensuring that
 * the resource constraint is not exceeded.
 *
 * @author  <a href="https://github.com/DenizAltunkapan">Deniz Altunkapan</a>
 */
public class ConstrainedShortestPath {

    /**
 *
 * Represents a graph using an adjacency list.
 * represents a 图 using an adjacency 列表.
 * This graph is designed for the Constrained Shortest Path Problem (CSPP).
 * this 图 is designed for the constrained shortest path problem (cspp).
 */
    public static class Graph {

        private List<List<Edge>> adjacencyList;

        public Graph(int numNodes) {
            adjacencyList = new ArrayList<>();
            for (int i = 0; i < numNodes; i++) {
                adjacencyList.add(new ArrayList<>());
            }
        }

        /**
 *
 * Adds an edge to the graph.
 * adds an 边 to the 图.
 * @param from the starting node
 * @param from the starting 节点
 * @param to the ending node
 * @param to the ending 节点
 * @param cost the cost of the edge
 * @param cost the cost of the 边
 * @param resource the resource required to traverse the edge
 * @param resource the resource required to traverse the 边
 */
        public void addEdge(int from, int to, int cost, int resource) {
            adjacencyList.get(from).add(new Edge(from, to, cost, resource));
        }

        /**
 *
 * Gets the edges that are adjacent to a given node.
 * gets the edges that are adjacent to a given 节点.
 * @param node the node to get the edges for
 * @param 节点 the 节点 to 获取 the edges for
 * @return the list of edges adjacent to the node
 * @返回 the 列表 of edges adjacent to the 节点
 */
        public List<Edge> getEdges(int node) {
            return adjacencyList.get(node);
        }

        /**
 *
 * Gets the number of nodes in the graph.
 * gets the number of nodes in the 图.
 * @return the number of nodes
 * @返回 the number of nodes
 */
        public int getNumNodes() {
            return adjacencyList.size();
        }

        public record Edge(int from, int to, int cost, int resource) {
        }
    }

    private Graph graph;
    private int maxResource;

    /**
 *
 * Constructs a CSPSolver with the given graph and maximum resource constraint.
 * constructs a cspsolver with the given 图 and 最大值 resource constraint.
 *
 * @param graph       the graph representing the problem
 * @param 图       the 图 representing the problem
 * @param maxResource the maximum allowable resource
 * @param maxresource the 最大值 allowable resource
 */
    public ConstrainedShortestPath(Graph graph, int maxResource) {
        this.graph = graph;
        this.maxResource = maxResource;
    }

    /**
 *
 * Solves the CSP to find the shortest path from the start node to the target node
 * solves the csp to 查找 the shortest path from the start 节点 to the target 节点
 * without exceeding the resource constraint.
 *
 * @param start  the starting node
 * @param start  the starting 节点
 * @param target the target node
 * @param target the target 节点
 * @return the minimum cost to reach the target node within the resource constraint,
 * @返回 the 最小值 cost to reach the target 节点 within the resource constraint,
 * or -1 if no valid path exists
 * or -1 if no 有效的 path exists
 */
    public int solve(int start, int target) {
        int numNodes = graph.getNumNodes();
        int[][] dp = new int[maxResource + 1][numNodes];

        // Initialize dp table with maximum values / 初始化 dp table with 最大值 values
        for (int i = 0; i <= maxResource; i++) {
            Arrays.fill(dp[i], Integer.MAX_VALUE);
        }
        dp[0][start] = 0;

        // Dynamic Programming: Iterate over resources and nodes / 动态规划: iterate over resources and nodes
        for (int r = 0; r <= maxResource; r++) {
            for (int u = 0; u < numNodes; u++) {
                if (dp[r][u] == Integer.MAX_VALUE) {
                    continue;
                }
                for (Graph.Edge edge : graph.getEdges(u)) {
                    int v = edge.to();
                    int cost = edge.cost();
                    int resource = edge.resource();

                    if (r + resource <= maxResource) {
                        dp[r + resource][v] = Math.min(dp[r + resource][v], dp[r][u] + cost);
                    }
                }
            }
        }

        // Find the minimum cost to reach the target node / 查找 the 最小值 cost to reach the target 节点
        int minCost = Integer.MAX_VALUE;
        for (int r = 0; r <= maxResource; r++) {
            minCost = Math.min(minCost, dp[r][target]);
        }

        return minCost == Integer.MAX_VALUE ? -1 : minCost;
    }
}
