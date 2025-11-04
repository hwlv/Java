package com.thealgorithms.greedyalgorithms;

import java.util.Arrays;

/**
 * Given a set of points and a number k.
  * 翻译：Given a set of points and a number k.
 * The goal is to minimize the maximum distance between any point and its nearest center.
  * 翻译：The goal is to minimize the maximum distance between any point and its nearest center.
 * Each point is assigned to the nearest center.
  * 翻译：Each point is assigned to the nearest center.
 * The distance between two points is the Euclidean distance.
  * 翻译：The distance between two points is the Euclidean distance.
 * The problem is NP-hard.
  * 翻译：The problem is NP-hard.
 *
 * @author Hardvan
 */
public final class KCenters {
    private KCenters() {
    }

    /**
     * Finds the maximum distance to the nearest center given k centers.
      * 翻译：Finds the maximum distance to the nearest center given k centers.
     * Steps:
      * 翻译：Steps:
     * 1. Initialize an array {@code selected} of size n and an array {@code maxDist} of size n.
      * 1. Initialize an 数组 {@code selected} of size n and an 数组 {@code maxDist} of size n.
     * 2. Set the first node as selected and update the maxDist array.
      * 2. Set the first 节点 as selected and 更新 the maxDist 数组.
     * 3. For each center, find the farthest node from the selected centers.
      * 3. For each center, find the farthest 节点 from the selected centers.
     * 4. Update the maxDist array.
      * 4. Update the maxDist 数组.
     * 5. Return the maximum distance to the nearest center.
      * 翻译：5. Return the maximum distance to the nearest center.
     *
     * @param distances matrix representing distances between nodes
     * @param k         the number of centers
     * @return the maximum distance to the nearest center
     */
    public static int findKCenters(int[][] distances, int k) {
        int n = distances.length;
        boolean[] selected = new boolean[n];
        int[] maxDist = new int[n];

        Arrays.fill(maxDist, Integer.MAX_VALUE);

        selected[0] = true;
        for (int i = 1; i < n; i++) {
            maxDist[i] = Math.min(maxDist[i], distances[0][i]);
        }

        for (int centers = 1; centers < k; centers++) {
            int farthest = -1;
            for (int i = 0; i < n; i++) {
                if (!selected[i] && (farthest == -1 || maxDist[i] > maxDist[farthest])) {
                    farthest = i;
                }
            }
            selected[farthest] = true;
            for (int i = 0; i < n; i++) {
                maxDist[i] = Math.min(maxDist[i], distances[farthest][i]);
            }
        }

        int result = 0;
        for (int dist : maxDist) {
            result = Math.max(result, dist);
        }
        return result;
    }
}
