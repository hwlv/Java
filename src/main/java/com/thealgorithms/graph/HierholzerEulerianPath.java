package com.thealgorithms.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 *
 * Implementation of Hierholzer's Algorithm for finding an Eulerian Path or Circuit
 * implementation of hierholzer's 算法 for finding an eulerian path or circuit
 * in a directed graph.
 * in a directed 图.
 *
 * <p>
 * An <b>Eulerian Circuit</b> is a path that starts and ends at the same vertex
 * an <b>eulerian circuit</b> is a path that starts and ends at the same 顶点
 * and visits every edge exactly once.
 * and visits every 边 exactly once.
 * </p>
 *
 * <p>
 * An <b>Eulerian Path</b> visits every edge exactly once but may start and end
 * an <b>eulerian path</b> visits every 边 exactly once but may start and end
 * at different vertices.
 * </p>
 *
 * <p>
 * <b>Algorithm Summary:</b><br>
 * <b>算法 summary:</b><br>
 * 1. Compute indegree and outdegree for all vertices.<br>
 * 1. 计算 indegree and outdegree for all vertices.<br>
 * 2. Check if the graph satisfies Eulerian path or circuit conditions.<br>
 * 2. 检查 if the 图 satisfies eulerian path or circuit conditions.<br>
 * 3. Verify that all vertices with non-zero degree are weakly connected (undirected connectivity).<br>
 * 4. Use Hierholzer’s algorithm to build the path by exploring unused edges iteratively.
 * 4. use hierholzer’s 算法 to build the path by exploring unused edges iteratively.
 * </p>
 *
 * <p>
 * <b>Time Complexity:</b> O(E + V).<br>
 * <b>时间复杂度:</b> o(e + v).<br>
 * <b>Space Complexity:</b> O(V + E).
 * <b>空间复杂度:</b> o(v + e).
 * </p>
 *
 * @author <a href="https:// en.wikipedia.org/wiki/Eulerian_path#Hierholzer's_algorithm">Wikipedia: Hierholzer algorithm</a> / en.wikipedia.org/wiki/eulerian_path#hierholzer's_algorithm">wikipedia: hierholzer 算法</a>
 * @author <a href="https://en.wikipedia.org/wiki/eulerian_path#hierholzer's_algorithm">wikipedia: hierholzer 算法</a>
 */
public class HierholzerEulerianPath {

    /**
 *
 * Simple directed graph represented by adjacency lists.
 * 简单的 directed 图 represented by adjacency lists.
 */
    public static class Graph {
        private final List<List<Integer>> adjacencyList;

        /**
 *
 * Constructs a graph with a given number of vertices.
 * constructs a 图 with a given number of vertices.
 *
 * @param numNodes number of vertices
 */
        public Graph(int numNodes) {
            adjacencyList = new ArrayList<>();
            for (int i = 0; i < numNodes; i++) {
                adjacencyList.add(new ArrayList<>());
            }
        }

        /**
 *
 * Adds a directed edge from vertex {@code from} to vertex {@code to}.
 * adds a directed 边 from 顶点 {@code from} to 顶点 {@code to}.
 *
 * @param from source vertex
 * @param from source 顶点
 * @param to   destination vertex
 * @param to   destination 顶点
 */
        public void addEdge(int from, int to) {
            adjacencyList.get(from).add(to);
        }

        /**
 *
 * Returns a list of outgoing edges from the given vertex.
 * returns a 列表 of outgoing edges from the given 顶点.
 *
 * @param node vertex index
 * @param 节点 顶点 索引
 * @return list of destination vertices
 * @返回 列表 of destination vertices
 */
        public List<Integer> getEdges(int node) {
            return adjacencyList.get(node);
        }

        /**
 *
 * Returns the number of vertices in the graph.
 * returns the number of vertices in the 图.
 *
 * @return number of vertices
 * @返回 number of vertices
 */
        public int getNumNodes() {
            return adjacencyList.size();
        }
    }

    private final Graph graph;

    /**
 *
 * Creates a Hierholzer solver for the given graph.
 * creates a hierholzer solver for the given 图.
 *
 * @param graph directed graph
 * @param 图 directed 图
 */
    public HierholzerEulerianPath(Graph graph) {
        this.graph = graph;
    }

    /**
 *
 * Finds an Eulerian Path or Circuit using Hierholzer’s Algorithm.
 * finds an eulerian path or circuit using hierholzer’s 算法.
 *
 * @return list of vertices representing the Eulerian Path/Circuit,
 * @返回 列表 of vertices representing the eulerian path/circuit,
 * or an empty list if none exists
 * or an 空的 列表 if none exists
 */
    public List<Integer> findEulerianPath() {
        int n = graph.getNumNodes();

        // empty graph -> no path / 空的 图 -> no path
        if (n == 0) {
            return new ArrayList<>();
        }

        int[] inDegree = new int[n];
        int[] outDegree = new int[n];
        int edgeCount = computeDegrees(inDegree, outDegree);

        // no edges -> single vertex response requested by tests: [0] / no edges -> single 顶点 response requested by tests: [0]
        if (edgeCount == 0) {
            return Collections.singletonList(0);
        }

        int startNode = determineStartNode(inDegree, outDegree);
        if (startNode == -1) {
            return new ArrayList<>();
        }

        if (!allNonZeroDegreeVerticesWeaklyConnected(startNode, n, outDegree, inDegree)) {
            return new ArrayList<>();
        }

        List<Integer> path = buildHierholzerPath(startNode, n);
        if (path.size() != edgeCount + 1) {
            return new ArrayList<>();
        }

        return rotateEulerianCircuitIfNeeded(path, outDegree, inDegree);
    }

    private int computeDegrees(int[] inDegree, int[] outDegree) {
        int edgeCount = 0;
        for (int u = 0; u < graph.getNumNodes(); u++) {
            for (int v : graph.getEdges(u)) {
                outDegree[u]++;
                inDegree[v]++;
                edgeCount++;
            }
        }
        return edgeCount;
    }

    private int determineStartNode(int[] inDegree, int[] outDegree) {
        int n = graph.getNumNodes();
        int startNode = -1;
        int startCount = 0;
        int endCount = 0;

        for (int i = 0; i < n; i++) {
            int diff = outDegree[i] - inDegree[i];
            if (diff == 1) {
                startNode = i;
                startCount++;
            } else if (diff == -1) {
                endCount++;
            } else if (Math.abs(diff) > 1) {
                return -1;
            }
        }

        if (!((startCount == 1 && endCount == 1) || (startCount == 0 && endCount == 0))) {
            return -1;
        }

        if (startNode == -1) {
            for (int i = 0; i < n; i++) {
                if (outDegree[i] > 0) {
                    startNode = i;
                    break;
                }
            }
        }
        return startNode;
    }

    private List<Integer> buildHierholzerPath(int startNode, int n) {
        List<Deque<Integer>> tempAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tempAdj.add(new ArrayDeque<>(graph.getEdges(i)));
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            if (!tempAdj.get(u).isEmpty()) {
                stack.push(tempAdj.get(u).pollFirst());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);
        return path;
    }

    private List<Integer> rotateEulerianCircuitIfNeeded(List<Integer> path, int[] outDegree, int[] inDegree) {
        int startCount = 0;
        int endCount = 0;
        for (int i = 0; i < outDegree.length; i++) {
            int diff = outDegree[i] - inDegree[i];
            if (diff == 1) {
                startCount++;
            } else if (diff == -1) {
                endCount++;
            }
        }

        if (startCount == 0 && endCount == 0 && !path.isEmpty()) {
            int preferredStart = -1;
            for (int i = 0; i < outDegree.length; i++) {
                if (outDegree[i] > 0) {
                    preferredStart = i;
                    break;
                }
            }

            if (preferredStart != -1 && path.get(0) != preferredStart) {
                int idx = 0;
                for (Integer node : path) { // replaced indexed loop
                    if (node == preferredStart) {
                        break;
                    }
                    idx++;
                }

                if (idx > 0) {
                    List<Integer> rotated = new ArrayList<>();
                    int currentIndex = 0;
                    for (Integer node : path) { // replaced indexed loop
                        if (currentIndex >= idx) {
                            rotated.add(node);
                        }
                        currentIndex++;
                    }
                    currentIndex = 0;
                    for (Integer node : path) { // replaced indexed loop
                        if (currentIndex < idx) {
                            rotated.add(node);
                        }
                        currentIndex++;
                    }
                    path = rotated;
                }
            }
        }
        return path;
    }

    /**
 *
 * Checks weak connectivity (undirected) among vertices that have non-zero degree.
 *
 * @param startNode node to start DFS from (must be a vertex with non-zero degree)
 * @param startnode 节点 to start dfs from (must be a 顶点 with non-zero degree)
 * @param n number of vertices
 * @param outDegree out-degree array
 * @param outdegree out-degree 数组
 * @param inDegree in-degree array
 * @param indegree in-degree 数组
 * @return true if all vertices having non-zero degree belong to a single weak component
 * @返回 true if all vertices having non-zero degree belong to a single weak component
 */
    private boolean allNonZeroDegreeVerticesWeaklyConnected(int startNode, int n, int[] outDegree, int[] inDegree) {
        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);
        visited[startNode] = true;

        while (!stack.isEmpty()) {
            int u = stack.pop();
            for (int v : graph.getEdges(u)) {
                if (!visited[v]) {
                    visited[v] = true;
                    stack.push(v);
                }
            }
            for (int x = 0; x < n; x++) {
                if (!visited[x]) {
                    for (int y : graph.getEdges(x)) {
                        if (y == u) {
                            visited[x] = true;
                            stack.push(x);
                            break;
                        }
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (outDegree[i] + inDegree[i] > 0 && !visited[i]) {
                return false;
            }
        }
        return true;
    }
}
