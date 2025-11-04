package com.thealgorithms.slidingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the MinSumKSizeSubarray class.
  * 单元测试，用于 the MinSumKSizeSub数组 类.
 *
 * @author Rashi Dashore (https://github.com/rashi07dashore)
 */
class MinSumKSizeSubarrayTest {

    /**
     * Test for the basic case of finding the minimum sum.
      * 翻译：Test for the basic case of finding the minimum sum.
     */
    @Test
    void testMinSumKSizeSubarray() {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        int expectedMinSum = 6; // Corrected: Minimum sum of a subarray of size 3 // Corrected: Minimum sum of a sub数组 of size 3
        assertEquals(expectedMinSum, MinSumKSizeSubarray.minSumKSizeSubarray(arr, k));
    }

    /**
     * Test for a different array and subarray size.
      * Test for a different 数组 and sub数组 size.
     */
    @Test
    void testMinSumKSizeSubarrayWithDifferentValues() {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        int expectedMinSum = 3; // 1 + 2 // 翻译：1 + 2
        assertEquals(expectedMinSum, MinSumKSizeSubarray.minSumKSizeSubarray(arr, k));
    }

    /**
     * Test for edge case with insufficient elements.
      * Test for 边 case with insufficient elements.
     */
    @Test
    void testMinSumKSizeSubarrayWithInsufficientElements() {
        int[] arr = {1, 2};
        int k = 3; // Not enough elements // 翻译：Not enough elements
        int expectedMinSum = -1; // Edge case // 翻译：Edge case
        assertEquals(expectedMinSum, MinSumKSizeSubarray.minSumKSizeSubarray(arr, k));
    }

    /**
     * Test for large array.
      * Test for large 数组.
     */
    @Test
    void testMinSumKSizeSubarrayWithLargeArray() {
        int[] arr = {5, 4, 3, 2, 1, 0, -1, -2, -3, -4};
        int k = 5;
        int expectedMinSum = -10; // -1 + -2 + -3 + -4 + 0 // 翻译：-1 + -2 + -3 + -4 + 0
        assertEquals(expectedMinSum, MinSumKSizeSubarray.minSumKSizeSubarray(arr, k));
    }

    /**
     * Test for array with negative numbers.
      * Test for 数组 with negative numbers.
     */
    @Test
    void testMinSumKSizeSubarrayWithNegativeNumbers() {
        int[] arr = {-1, -2, -3, -4, -5};
        int k = 2;
        int expectedMinSum = -9; // -4 + -5 // 翻译：-4 + -5
        assertEquals(expectedMinSum, MinSumKSizeSubarray.minSumKSizeSubarray(arr, k));
    }

    /**
     * Test for the case where k equals the array length.
      * Test for the case where k equals the 数组 length.
     */
    @Test
    void testMinSumKSizeSubarrayWithKEqualToArrayLength() {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 5;
        int expectedMinSum = 15; // 1 + 2 + 3 + 4 + 5 // 翻译：1 + 2 + 3 + 4 + 5
        assertEquals(expectedMinSum, MinSumKSizeSubarray.minSumKSizeSubarray(arr, k));
    }
}
