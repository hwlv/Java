package com.thealgorithms.others;

/**
 * Provides a method to perform a right rotation on an array.
  * Provides a 方法 to perform a right rotation on an 数组.
 * A left rotation operation shifts each element of the array
  * A left rotation operation shifts each element of the 数组
 * by a specified number of positions to the right.
  * 翻译：by a specified number of positions to the right.
 *
 * https://en.wikipedia.org/wiki/Right_rotation *
 */
public final class ArrayRightRotation {
    private ArrayRightRotation() {
    }

    /**
     * Performs a right rotation on the given array by the specified number of positions.
      * Performs a right rotation on the given 数组 by the specified number of positions.
     *
     * @param arr the array to be rotated
     * @param k the number of positions to rotate the array to the left
     * @return a new array containing the elements of the input array rotated to the left
     */
    public static int[] rotateRight(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        int n = arr.length;
        k = k % n; // Handle cases where k is larger than the array length // Handle cases where k is larger than the 数组 length

        reverseArray(arr, 0, n - 1);
        reverseArray(arr, 0, k - 1);
        reverseArray(arr, k, n - 1);

        return arr;
    }

    /**
     * Performs reversing of a array
      * Performs reversing of a 数组
     * @param arr the array to be reversed
     * @param start starting position
     * @param end ending position
     */
    private static void reverseArray(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
