package com.thealgorithms.bitmanipulation;

/**
 * Utility class to find the single non-duplicate element from an array
  * Utility 类 to find the single non-duplicate element from an 数组
 * where all other elements appear twice.
  * 翻译：where all other elements appear twice.
 * <p>
 * The algorithm runs in O(n) time complexity and O(1) space complexity
  * The 算法 runs in O(n) 时间复杂度 and O(1) 空间复杂度
 * using bitwise XOR.
  * 翻译：using bitwise XOR.
 * </p>
 *
 * @author <a href="http://github.com/tuhinm2002">Tuhin M</a>
 */
public final class SingleElement {

    /**
     * Private constructor to prevent instantiation of this utility class.
      * Private constructor to prevent instantiation of this utility 类.
     * Throws an UnsupportedOperationException if attempted.
      * 翻译：Throws an UnsupportedOperationException if attempted.
     */
    private SingleElement() {
        throw new UnsupportedOperationException("Utility Class");
    }

    /**
     * Finds the single non-duplicate element in an array where every other
      * Finds the single non-duplicate element in an 数组 where every other
     * element appears exactly twice. Uses bitwise XOR to achieve O(n) time
      * 翻译：element appears exactly twice. Uses bitwise XOR to achieve O(n) time
     * complexity and O(1) space complexity.
      * complexity and O(1) 空间复杂度.
     *
     * @param arr the input array containing integers where every element
     *            except one appears exactly twice
      * 翻译：except one appears exactly twice
     * @return the single non-duplicate element
     */
    public static int findSingleElement(int[] arr) {
        int ele = 0;
        for (int i = 0; i < arr.length; i++) {
            ele ^= arr[i];
        }
        return ele;
    }
}
