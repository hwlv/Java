package com.thealgorithms.maths;

import java.util.Arrays;

/**
 * Utility class for calculating the median of an array of integers.
  * Utility 类 for calculating the median of an 数组 of integers.
 * The median is the middle value in a sorted list of numbers. If the list has
  * The median is the middle value in a sorted 列表 of numbers. If the 列表 has
 * an even number
  * 翻译：an even number
 * of elements, the median is the average of the two middle values.
  * 翻译：of elements, the median is the average of the two middle values.
 *
 * <p>
 * Time Complexity: O(n log n) due to sorting
  * Time Complexity: O(n log n) due to 排序
 * <p>
 * Space Complexity: O(1) if sorting is done in-place
  * Space Complexity: O(1) if 排序 is done in-place
 *
 * @see <a href="https://en.wikipedia.org/wiki/Median">Median (Wikipedia)</a>
 * @see <a href=
 *      "https://www.khanacademy.org/math/statistics-probability/summarizing-quantitative-data/mean-median-basics/a/mean-median-and-mode-review">Mean,
 *      Median, and Mode Review</a>
 */
public final class Median {
    private Median() {
    }

    /**
     * Calculates the median of an array of integers.
      * Calculates the median of an 数组 of integers.
     * The array is sorted internally, so the original order is not preserved.
      * The 数组 is sorted internally, so the original order is not preserved.
     * For arrays with an odd number of elements, returns the middle element.
      * For 数组s with an odd number of elements, 返回s the middle element.
     * For arrays with an even number of elements, returns the average of the two
      * For 数组s with an even number of elements, 返回s the average of the two
     * middle elements.
      * 翻译：middle elements.
     *
     * @param values the array of integers to find the median of (can be unsorted)
     * @return the median value as a double
     * @throws IllegalArgumentException if the input array is empty or null
     */
    public static double median(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Values array cannot be empty or null");
        }

        Arrays.sort(values);
        int length = values.length;
        if (length % 2 == 0) {
            return (values[length / 2] + values[length / 2 - 1]) / 2.0;
        } else {
            return values[length / 2];
        }
    }
}
