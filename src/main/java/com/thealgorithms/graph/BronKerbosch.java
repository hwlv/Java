package com.thealgorithms.graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 * Implementation of the Bron–Kerbosch algorithm with pivoting for enumerating all maximal cliques
 * implementation of the bron–kerbosch 算法 with pivoting for enumerating all maximal cliques
 * in an undirected graph.
 * in an undirected 图.
 *
 * <p>The input graph is represented as an adjacency list where {@code adjacency.get(u)} returns the
 * <p>the input 图 is represented as an adjacency 列表 where {@code adjacency.获取(u)} returns the
 * set of vertices adjacent to {@code u}. The algorithm runs in time proportional to the number of
 * 设置 of vertices adjacent to {@code u}. the 算法 runs in time proportional to the number of
 * maximal cliques produced and is widely used for clique enumeration problems.</p>
 *
 * @author <a href="https:// en.wikipedia.org/wiki/Bron%E2%80%93Kerbosch_algorithm">Wikipedia: Bron–Kerbosch algorithm</a> / en.wikipedia.org/wiki/bron%e2%80%93kerbosch_algorithm">wikipedia: bron–kerbosch 算法</a>
 * @author <a href="https://en.wikipedia.org/wiki/bron%e2%80%93kerbosch_algorithm">wikipedia: bron–kerbosch 算法</a>
 */
public final class BronKerbosch {

    private BronKerbosch() {
    }

    /**
 *
 * Finds all maximal cliques of the provided graph.
 * finds all maximal cliques of the provided 图.
 *
 * @param adjacency adjacency list where {@code adjacency.size()} equals the number of vertices
 * @param adjacency adjacency 列表 where {@code adjacency.size()} equals the number of vertices
 * @return a list containing every maximal clique, each represented as a {@link Set} of vertices
 * @返回 a 列表 containing every maximal clique, each represented as a {@link 设置} of vertices
 * @throws IllegalArgumentException if the adjacency list is {@code null}, contains {@code null}
 * @throws illegalargumentexception if the adjacency 列表 is {@code 空值的}, contains {@code 空值的}
 * entries, or references invalid vertices
 * entries, or references 无效的 vertices
 */
    public static List<Set<Integer>> findMaximalCliques(List<Set<Integer>> adjacency) {
        if (adjacency == null) {
            throw new IllegalArgumentException("Adjacency list must not be null");
        }

        int n = adjacency.size();
        List<Set<Integer>> graph = new ArrayList<>(n);
        for (int u = 0; u < n; u++) {
            Set<Integer> neighbors = adjacency.get(u);
            if (neighbors == null) {
                throw new IllegalArgumentException("Adjacency list must not contain null sets");
            }
            Set<Integer> copy = new HashSet<>();
            for (int v : neighbors) {
                if (v < 0 || v >= n) {
                    throw new IllegalArgumentException("Neighbor index out of bounds: " + v);
                }
                if (v != u) {
                    copy.add(v);
                }
            }
            graph.add(copy);
        }

        Set<Integer> r = new HashSet<>();
        Set<Integer> p = new HashSet<>();
        Set<Integer> x = new HashSet<>();
        for (int v = 0; v < n; v++) {
            p.add(v);
        }

        List<Set<Integer>> cliques = new ArrayList<>();
        bronKerboschPivot(r, p, x, graph, cliques);
        return cliques;
    }

    private static void bronKerboschPivot(Set<Integer> r, Set<Integer> p, Set<Integer> x, List<Set<Integer>> graph, List<Set<Integer>> cliques) {
        if (p.isEmpty() && x.isEmpty()) {
            cliques.add(new HashSet<>(r));
            return;
        }

        int pivot = choosePivot(p, x, graph);
        Set<Integer> candidates = new HashSet<>(p);
        if (pivot != -1) {
            candidates.removeAll(graph.get(pivot));
        }

        for (Integer v : candidates) {
            r.add(v);
            Set<Integer> newP = intersection(p, graph.get(v));
            Set<Integer> newX = intersection(x, graph.get(v));
            bronKerboschPivot(r, newP, newX, graph, cliques);
            r.remove(v);
            p.remove(v);
            x.add(v);
        }
    }

    private static int choosePivot(Set<Integer> p, Set<Integer> x, List<Set<Integer>> graph) {
        int pivot = -1;
        int maxDegree = -1;
        Set<Integer> union = new HashSet<>(p);
        union.addAll(x);
        for (Integer v : union) {
            int degree = graph.get(v).size();
            if (degree > maxDegree) {
                maxDegree = degree;
                pivot = v;
            }
        }
        return pivot;
    }

    private static Set<Integer> intersection(Set<Integer> base, Set<Integer> neighbors) {
        Set<Integer> result = new HashSet<>();
        for (Integer v : base) {
            if (neighbors.contains(v)) {
                result.add(v);
            }
        }
        return result;
    }
}
