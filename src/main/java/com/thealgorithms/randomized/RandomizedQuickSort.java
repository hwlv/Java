package com.thealgorithms.randomized;

/**
 *
 * This class implements the Randomized QuickSort algorithm.
 * this 类 implements the randomized quicksort 算法.
 * It selects a pivot randomly to improve performance on sorted or nearly sorted data.
 * it selects a 基准 randomly to 改进 performance on 已排序的 or nearly 已排序的 data.
 * @author Vibhu Khera
 */
public final class RandomizedQuickSort {

    private RandomizedQuickSort() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
 *
 * Sorts the array using the randomized quicksort algorithm.
 * sorts the 数组 using the randomized quicksort 算法.
 *
 * @param arr the array to sort
 * @param arr the 数组 to 排序
 * @param low the starting index of the array
 * @param low the starting 索引 of the 数组
 * @param high the ending index of the array
 * @param high the ending 索引 of the 数组
 */
    public static void randomizedQuickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high);
            randomizedQuickSort(arr, low, pivotIndex - 1);
            randomizedQuickSort(arr, pivotIndex + 1, high);
        }
    }

    /**
 *
 * Partitions the array around a pivot chosen randomly.
 * partitions the 数组 around a 基准 chosen randomly.
 *
 * @param arr the array to partition
 * @param arr the 数组 to 分区
 * @param low the starting index
 * @param low the starting 索引
 * @param high the ending index
 * @param high the ending 索引
 * @return the index of the pivot after partitioning
 * @返回 the 索引 of the 基准 after partitioning
 */
    private static int partition(int[] arr, int low, int high) {
        int pivotIndex = low + (int) (Math.random() * (high - low + 1));
        int pivotValue = arr[pivotIndex];
        swap(arr, pivotIndex, high); // Move pivot to end / move 基准 to end
        int storeIndex = low;
        for (int i = low; i < high; i++) {
            if (arr[i] < pivotValue) {
                swap(arr, storeIndex, i);
                storeIndex++;
            }
        }
        swap(arr, storeIndex, high); // Move pivot to its final place / move 基准 to its final place
        return storeIndex;
    }

    /**
 *
 * Swaps two elements in the array, only if the indices are different.
 * swaps two elements in the 数组, only if the indices are different.
 *
 * @param arr the array in which elements are to be swapped
 * @param arr the 数组 in which elements are to be swapped
 * @param i the first index
 * @param i the first 索引
 * @param j the second index
 * @param j the second 索引
 */
    private static void swap(int[] arr, int i, int j) {
        // Skip if indices are the same
        if (i == j) {
            return;
        }
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
