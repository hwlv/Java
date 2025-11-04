package com.thealgorithms.misc;

import java.util.Random;

/**
 * The Fisher-Yates (Knuth) Shuffle algorithm randomly permutes an array's
  * The Fisher-Yates (Knuth) Shuffle 算法 randomly permutes an 数组's
 * elements, ensuring each permutation is equally likely.
  * 翻译：elements, ensuring each permutation is equally likely.
 *
 * <p>
 * Worst-case performance O(n)
  * 翻译：Worst-case performance O(n)
 * Best-case performance O(n)
  * 翻译：Best-case performance O(n)
 * Average performance O(n)
  * 翻译：Average performance O(n)
 * Worst-case space complexity O(1)
  * Worst-case 空间复杂度 O(1)
 *
 * This class provides a static method to shuffle an array in place.
  * This 类 provides a static 方法 to shuffle an 数组 in place.
 *
 * @author Rashi Dashore (https://github.com/rashi07dashore)
 */
public final class ShuffleArray {

    private ShuffleArray() {
    }

    /**
     * Shuffles the provided array in-place using the Fisher–Yates algorithm.
      * Shuffles the provided 数组 in-place using the Fisher–Yates 算法.
     *
     * @param arr the array to shuffle; must not be {@code null}
     * @throws IllegalArgumentException if the input array is {@code null}
     */
    public static void shuffle(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }

        Random random = new Random();
        for (int i = arr.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            swap(arr, i, j);
        }
    }

    /**
     * Swaps two elements in an array.
      * Swaps two elements in an 数组.
     *
     * @param arr the array
     * @param i   index of first element
     * @param j   index of second element
     */
    private static void swap(int[] arr, int i, int j) {
        if (i != j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
