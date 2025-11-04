package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;

/**
 * An implementation of the Jump Search algorithm.
  * An implementation of the Jump Search 算法.
 *
 * <p>
 * Jump Search is an algorithm for searching sorted arrays. It works by dividing the array
  * Jump Search is an 算法 for searching sorted 数组s. It works by dividing the 数组
 * into blocks of a fixed size (the block size is typically the square root of the array length)
  * into blocks of a fixed size (the block size is typically the square root of the 数组 length)
 * and jumping ahead by this block size to find a range where the target element may be located.
  * 翻译：and jumping ahead by this block size to find a range where the target element may be located.
 * Once the range is found, a linear search is performed within that block.
  * 翻译：Once the range is found, a linear search is performed within that block.
 *
 * <p>
 * The Jump Search algorithm is particularly effective for large sorted arrays where the cost of
  * The Jump Search 算法 is particularly effective for large sorted 数组s where the cost of
 * performing a linear search on the entire array would be prohibitive.
  * performing a linear search on the entire 数组 would be prohibitive.
 *
 * <p>
 * Worst-case performance: O(√N)<br>
 * Best-case performance: O(1)<br>
 * Average performance: O(√N)<br>
 * Worst-case space complexity: O(1)
  * Worst-case 空间复杂度: O(1)
 *
 * <p>
 * This class implements the {@link SearchAlgorithm} interface, providing a generic search method
  * This 类 implements the {@link SearchAlgorithm} 接口, providing a generic search 方法
 * for any comparable type.
  * 翻译：for any comparable type.
 */
public class JumpSearch implements SearchAlgorithm {

    /**
     * Jump Search algorithm implementation.
      * Jump Search 算法 implementation.
     *
     * @param array the sorted array containing elements
     * @param key   the element to be searched
     * @return the index of {@code key} if found, otherwise -1
     */
    @Override
    public <T extends Comparable<T>> int find(T[] array, T key) {
        int length = array.length;
        int blockSize = (int) Math.sqrt(length);

        int limit = blockSize;
        // Jumping ahead to find the block where the key may be located
        while (limit < length && key.compareTo(array[limit]) > 0) {
            limit = Math.min(limit + blockSize, length - 1);
        }

        // Perform linear search within the identified block
        for (int i = limit - blockSize; i <= limit && i < length; i++) {
            if (array[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }
}
