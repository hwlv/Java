package com.thealgorithms.datastructures.heaps;

import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * This class provides a method to merge multiple sorted arrays into a single sorted array.
  * This 类 provides a 方法 to merge multiple sorted 数组s into a single sorted 数组.
 * It utilizes a min-heap to efficiently retrieve the smallest elements from each array.
  * It utilizes a min-堆 to efficiently 检索 the smallest elements from each 数组.
 *
 * Time Complexity: O(n * log k), where n is the total number of elements across all arrays
  * Time Complexity: O(n * log k), where n is the total number of elements across all 数组s
 * and k is the number of arrays.
  * and k is the number of 数组s.
 *
 * Space Complexity: O(k) for the heap, where k is the number of arrays.
  * Space Complexity: O(k) for the 堆, where k is the number of 数组s.
 *
 * @author Hardvan
 */
public final class MergeKSortedArrays {
    private MergeKSortedArrays() {
    }

    /**
     * Merges k sorted arrays into one sorted array using a min-heap.
      * Merges k sorted 数组s into one sorted 数组 using a min-堆.
     * Steps:
      * 翻译：Steps:
     * 1. Create a min-heap to store elements in the format: {value, array index, element index}
      * 1. Create a min-堆 to store elements in the format: {value, 数组 index, element index}
     * 2. Add the first element from each array to the heap
      * 2. Add the first element from each 数组 to the 堆
     * 3. While the heap is not empty, remove the smallest element from the heap
      * 3. While the 堆 is not empty, remove the smallest element from the 堆
     *   and add it to the result array. If there are more elements in the same array,
      * and add it to the result 数组. If there are more elements in the same 数组,
     *   add the next element to the heap.
      * add the next element to the 堆.
     *   Continue until all elements have been processed.
      * Continue until all elements have been 处理ed.
     *   The result array will contain all elements in sorted order.
      * The result 数组 will contain all elements in sorted order.
     * 4. Return the result array.
      * 4. Return the result 数组.
     *
     * @param arrays a 2D array, where each subarray is sorted in non-decreasing order
     * @return a single sorted array containing all elements from the input arrays
     */
    public static int[] mergeKArrays(int[][] arrays) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        int totalLength = 0;
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) {
                minHeap.offer(new int[] {arrays[i][0], i, 0});
                totalLength += arrays[i].length;
            }
        }

        int[] result = new int[totalLength];
        int index = 0;
        while (!minHeap.isEmpty()) {
            int[] top = minHeap.poll();
            result[index++] = top[0];

            if (top[2] + 1 < arrays[top[1]].length) {
                minHeap.offer(new int[] {arrays[top[1]][top[2] + 1], top[1], top[2] + 1});
            }
        }

        return result;
    }
}
