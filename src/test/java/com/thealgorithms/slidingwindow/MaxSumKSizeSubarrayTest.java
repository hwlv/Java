package com.thealgorithms.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the MaxSumKSizeSubarray class.
  * 单元测试，用于 the MaxSumKSizeSub数组 类.
 *
 * @author Your Name (https://github.com/Chiefpatwal)
 */
class MaxSumKSizeSubarrayTest {

    /**
     * Test for the basic case of finding the maximum sum.
      * 翻译：Test for the basic case of finding the maximum sum.
     */
    @Test
    void testMaxSumKSizeSubarray() {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        int expectedMaxSum = 9; // 4 + 5 // 翻译：4 + 5
        assertEquals(expectedMaxSum, MaxSumKSizeSubarray.maxSumKSizeSubarray(arr, k));
    }

    /**
     * Test for a different array and subarray size.
      * Test for a different 数组 and sub数组 size.
     */
    @Test
    void testMaxSumKSizeSubarrayWithDifferentValues() {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int expectedMaxSum = 9; // 5 + 1 + 3 // 翻译：5 + 1 + 3
        assertEquals(expectedMaxSum, MaxSumKSizeSubarray.maxSumKSizeSubarray(arr, k));
    }

    /**
     * Test for edge case with insufficient elements.
      * Test for 边 case with insufficient elements.
     */
    @Test
    void testMaxSumKSizeSubarrayWithInsufficientElements() {
        int[] arr = {1, 2};
        int k = 3; // Not enough elements // 翻译：Not enough elements
        int expectedMaxSum = -1; // Edge case // 翻译：Edge case
        assertEquals(expectedMaxSum, MaxSumKSizeSubarray.maxSumKSizeSubarray(arr, k));
    }

    /**
     * Test for large array.
      * Test for large 数组.
     */
    @Test
    void testMaxSumKSizeSubarrayWithLargeArray() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int k = 5;
        int expectedMaxSum = 40; // 6 + 7 + 8 + 9 + 10 // 翻译：6 + 7 + 8 + 9 + 10
        assertEquals(expectedMaxSum, MaxSumKSizeSubarray.maxSumKSizeSubarray(arr, k));
    }

    /**
     * Test for array with negative numbers.
      * Test for 数组 with negative numbers.
     */
    @Test
    void testMaxSumKSizeSubarrayWithNegativeNumbers() {
        int[] arr = {-1, -2, -3, -4, -5};
        int k = 2;
        int expectedMaxSum = -3; // -1 + -2 // 翻译：-1 + -2
        assertEquals(expectedMaxSum, MaxSumKSizeSubarray.maxSumKSizeSubarray(arr, k));
    }

    /**
     * Test for the case where k equals the array length.
      * Test for the case where k equals the 数组 length.
     */
    @Test
    void testMaxSumKSizeSubarrayWithKEqualToArrayLength() {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 5;
        int expectedMaxSum = 15; // 1 + 2 + 3 + 4 + 5 // 翻译：1 + 2 + 3 + 4 + 5
        assertEquals(expectedMaxSum, MaxSumKSizeSubarray.maxSumKSizeSubarray(arr, k));
    }
}
