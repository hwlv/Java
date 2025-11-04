package com.thealgorithms.others;

/**
 *
 * Provides a method to perform a left rotation on an array.
 * provides a 方法 to perform a left rotation on an 数组.
 * A left rotation operation shifts each element of the array
 * a left rotation operation shifts each 元素 of the 数组
 * by a specified number of positions to the left.
 *
 * @author sangin-lee
 */
public final class ArrayLeftRotation {
    private ArrayLeftRotation() {
    }

    /**
 *
 * Performs a left rotation on the given array by the specified number of positions.
 * performs a left rotation on the given 数组 by the specified number of positions.
 *
 * @param arr the array to be rotated
 * @param arr the 数组 to be rotated
 * @param n the number of positions to rotate the array to the left
 * @param n the number of positions to 旋转 the 数组 to the left
 * @return a new array containing the elements of the input array rotated to the left
 * @返回 a new 数组 containing the elements of the input 数组 rotated to the left
 */
    public static int[] rotateLeft(int[] arr, int n) {
        int size = arr.length;

        // Handle cases where array is empty or rotation count is zero / handle cases where 数组 is 空的 or rotation count is zero
        if (size == 0 || n <= 0) {
            return arr.clone();
        }

        // Normalize the number of rotations
        n = n % size;
        if (n == 0) {
            return arr.clone();
        }

        int[] rotated = new int[size];

        // Perform rotation
        for (int i = 0; i < size; i++) {
            rotated[i] = arr[(i + n) % size];
        }

        return rotated;
    }
}
