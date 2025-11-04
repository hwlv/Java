package com.thealgorithms.bitmanipulation;

/**
 * This class provides a method to find the element that appears an
  * This 类 provides a 方法 to find the element that appears an
 * odd number of times in an array. All other elements in the array
  * odd number of times in an 数组. All other elements in the 数组
 * must appear an even number of times for the logic to work.
  * 翻译：must appear an even number of times for the logic to work.
 *
 * The solution uses the XOR operation, which has the following properties:
  * 翻译：The solution uses the XOR operation, which has the following properties:
 * - a ^ a = 0 (XOR-ing the same numbers cancels them out)
  * 翻译：- a ^ a = 0 (XOR-ing the same numbers cancels them out)
 * - a ^ 0 = a
  * 翻译：- a ^ 0 = a
 * - XOR is commutative and associative.
  * 翻译：- XOR is commutative and associative.
 *
 * Time Complexity: O(n), where n is the size of the array.
  * Time Complexity: O(n), where n is the size of the 数组.
 * Space Complexity: O(1), as no extra space is used.
  * 翻译：Space Complexity: O(1), as no extra space is used.
 *
 * Usage Example:
  * 翻译：Usage Example:
 * int result = NumberAppearingOddTimes.findOddOccurrence(new int[]{1, 2, 1, 2, 3});
  * 翻译：int result = NumberAppearingOddTimes.findOddOccurrence(new int[]{1, 2, 1, 2, 3});
 * // result will be 3
 *
 * @author Lakshyajeet Singh Goyal (https://github.com/DarkMatter-999)
 */

public final class NumberAppearingOddTimes {
    private NumberAppearingOddTimes() {
    }

    /**
     * Finds the element in the array that appears an odd number of times.
      * Finds the element in the 数组 that appears an odd number of times.
     *
     * @param arr the input array containing integers, where all elements
     *            except one appear an even number of times.
      * 翻译：except one appear an even number of times.
     * @return the integer that appears an odd number of times.
     */
    public static int findOddOccurrence(int[] arr) {
        int result = 0;
        for (int num : arr) {
            result ^= num;
        }
        return result;
    }
}
