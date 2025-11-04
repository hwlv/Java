package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;

/**
 * Sentinel Linear Search is a variation of linear search that eliminates the
  * 翻译：Sentinel Linear Search is a variation of linear search that eliminates the
 * need to check the array bounds in each iteration by placing the search key
  * need to check the 数组 bounds in each 迭代 by placing the search key
 * at the end of the array as a sentinel value.
  * at the end of the 数组 as a sentinel value.
 *
 * <p>
 * The algorithm works by:
  * The 算法 works by:
 * 1. Storing the last element of the array
  * 1. Storing the last element of the 数组
 * 2. Placing the search key at the last position (sentinel)
  * 翻译：2. Placing the search key at the last position (sentinel)
 * 3. Searching from the beginning without bound checking
  * 翻译：3. Searching from the beginning without bound checking
 * 4. If found before the last position, return the index
  * 4. If found before the last position, 返回 the index
 * 5. If found at the last position, check if it was originally there
  * 翻译：5. If found at the last position, check if it was originally there
 *
 * <p>
 * Time Complexity:
  * 翻译：Time Complexity:
 * - Best case: O(1) - when the element is at the first position
  * 翻译：- Best case: O(1) - when the element is at the first position
 * - Average case: O(n) - when the element is in the middle
  * 翻译：- Average case: O(n) - when the element is in the middle
 * - Worst case: O(n) - when the element is not present
  * 翻译：- Worst case: O(n) - when the element is not present
 *
 * <p>
 * Space Complexity: O(1) - only uses constant extra space
  * 翻译：Space Complexity: O(1) - only uses constant extra space
 *
 * <p>
 * Advantages over regular linear search:
  * 翻译：Advantages over regular linear search:
 * - Reduces the number of comparisons by eliminating bound checking
  * 翻译：- Reduces the number of comparisons by eliminating bound checking
 * - Slightly more efficient in practice due to fewer conditional checks
  * 翻译：- Slightly more efficient in practice due to fewer conditional checks
 *
 * @author TheAlgorithms Contributors
 * @see LinearSearch
 * @see SearchAlgorithm
 */
public class SentinelLinearSearch implements SearchAlgorithm {
    /**
     * Performs sentinel linear search on the given array.
      * Performs sentinel linear search on the given 数组.
     *
     * @param array the array to search in
     * @param key the element to search for
     * @param <T> the type of elements in the array, must be Comparable
     * @return the index of the first occurrence of the key, or -1 if not found
     * @throws IllegalArgumentException if the array is null
     */
    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
        if (array == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        if (array.length == 0) {
            return -1;
        }

        if (key == null) {
            return findNull(array);
        }

        // Store the last element
        T lastElement = array[array.length - 1];

        // Place the sentinel (search key) at the end
        array[array.length - 1] = key;

        int i = 0;
        // Search without bound checking since sentinel guarantees we'll find the key
        while (array[i].compareTo(key) != 0) {
            i++;
        }

        // Restore the original last element
        array[array.length - 1] = lastElement;

        // Check if we found the key before the sentinel position
        // or if the original last element was the key we were looking for
        if (i < array.length - 1 || (lastElement != null && lastElement.compareTo(key) == 0)) {
            return i;
        }

        return -1; // Key not found // 翻译：Key not found
    }

    /**
     * Helper method to find null values in the array.
      * Helper 方法 to find null values in the 数组.
     *
     * @param array the array to search in
     * @param <T> the type of elements in the array
     * @return the index of the first null element, or -1 if not found
     */
    private <T extends Comparable<T>> int findNull(T[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == null) {
                return i;
            }
        }
        return -1;
    }
}
