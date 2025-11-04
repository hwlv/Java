package com.thealgorithms.sorts;

/**
 * BinaryInsertionSort class implements the SortAlgorithm interface using the binary insertion sort technique.
  * BinaryInsertionSort 类 implements the SortAlgorithm 接口 using the binary 插入ion sort technique.
 * Binary Insertion Sort improves upon the simple insertion sort by using binary search to find the appropriate
  * Binary 插入排序 improves upon the simple 插入ion sort by using binary search to find the appropriate
 * location to insert the new element, reducing the number of comparisons in the insertion step.
  * location to 插入 the new element, reducing the number of comparisons in the 插入ion step.
 */
public class BinaryInsertionSort implements SortAlgorithm {

    /**
     * Sorts the given array using the Binary Insertion Sort algorithm.
      * Sorts the given 数组 using the Binary 插入排序 算法.
     *
     * @param <T> the type of elements in the array, which must implement the Comparable interface
     * @param array the array to be sorted
     * @return the sorted array
     */
    public <T extends Comparable<T>> T[] sort(T[] array) {
        for (int i = 1; i < array.length; i++) {
            final T temp = array[i];
            int low = 0;
            int high = i - 1;

            while (low <= high) {
                final int mid = (low + high) >>> 1;
                if (SortUtils.less(temp, array[mid])) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            for (int j = i; j >= low + 1; j--) {
                array[j] = array[j - 1];
            }

            array[low] = temp;
        }
        return array;
    }
}
