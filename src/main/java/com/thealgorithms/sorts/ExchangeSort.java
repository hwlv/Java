package com.thealgorithms.sorts;

/**
 * ExchangeSort is an implementation of the Exchange Sort algorithm.
  * ExchangeSort is an implementation of the Exchange Sort 算法.
 *
 * <p>
 * Exchange sort works by comparing each element with all subsequent elements,
  * 翻译：Exchange sort works by comparing each element with all subsequent elements,
 * swapping where needed, to ensure the correct placement of each element
  * 交换ping where needed, to ensure the correct placement of each element
 * in the final sorted order. It iteratively performs this process for each
  * in the final sorted order. It iteratively performs this 处理 for each
 * element in the array. While it lacks the advantage of bubble sort in
  * element in the 数组. While it lacks the advantage of bubble sort in
 * detecting sorted lists in one pass, it can be more efficient than bubble sort
  * detecting sorted 列表s in one pass, it can be more efficient than bubble sort
 * due to a constant factor (one less pass over the data to be sorted; half as
  * 翻译：due to a constant factor (one less pass over the data to be sorted; half as
 * many total comparisons) in worst-case scenarios.
  * 翻译：many total comparisons) in worst-case scenarios.
 * </p>
 *
 * <p>
 * Reference: https://en.wikipedia.org/wiki/Sorting_algorithm#Exchange_sort
 * </p>
 *
 * @author 555vedant (Vedant Kasar)
 */
class ExchangeSort implements SortAlgorithm {
    /**
     * Implementation of Exchange Sort Algorithm
      * Implementation of Exchange 排序算法
     *
     * @param array the array to be sorted.
     * @param <T>   the type of elements in the array.
     * @return the sorted array.
     */
    @Override
    public <T extends Comparable<T>> T[] sort(T[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (SortUtils.greater(array[i], array[j])) {
                    SortUtils.swap(array, i, j);
                }
            }
        }
        return array;
    }
}
