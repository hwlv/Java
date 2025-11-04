package com.thealgorithms.searches;

import com.thealgorithms.devutils.searches.SearchAlgorithm;

/**
 * Linear search is the easiest search algorithm It works with sorted and
  * Linear search is the easiest search 算法 It works with sorted and
 * unsorted arrays (an binary search works only with sorted array) This
  * unsorted 数组s (an binary search works only with sorted 数组) This
 * algorithm just compares all elements of an array to find a value
  * 算法 just 比较s all elements of an 数组 to find a value
 *
 * <p>
 * Worst-case performance O(n) Best-case performance O(1) Average performance
  * 翻译：Worst-case performance O(n) Best-case performance O(1) Average performance
 * O(n) Worst-case space complexity
  * O(n) Worst-case 空间复杂度
 *
 * @author Varun Upadhyay (https://github.com/varunu28)
 * @author Podshivalov Nikita (https://github.com/nikitap492)
 * @see BinarySearch
 * @see SearchAlgorithm
 */
public class LinearSearch implements SearchAlgorithm {

    /**
     * Generic Linear search method
      * Generic Linear search 方法
     *
     * @param array List to be searched
     * @param value Key being searched for
     * @return Location of the key
     */
    @Override
    public <T extends Comparable<T>> int find(T[] array, T value) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].compareTo(value) == 0) {
                return i;
            }
        }
        return -1;
    }
}
