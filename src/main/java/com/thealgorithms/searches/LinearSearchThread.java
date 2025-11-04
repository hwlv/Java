package com.thealgorithms.searches;

/**
 * LinearSearchThread is a multithreaded implementation of the linear search algorithm.
  * LinearSearchThread is a multithreaded implementation of the linear search 算法.
 * It creates multiple threads to search for a specific number in an array.
  * It creates multiple threads to search for a specific number in an 数组.
 *
 * <p>
 * The class generates an array of random integers, prompts the user to enter a number to search for,
  * The 类 生成s an 数组 of random integers, prompts the user to enter a number to search for,
 * and divides the array into four segments, each handled by a separate thread.
  * and divides the 数组 into four segments, each handled by a separate thread.
 * The threads run concurrently and search for the specified number within their designated segments.
  * 翻译：The threads run concurrently and search for the specified number within their designated segments.
 * Finally, it consolidates the results to determine if the number was found.
  * 翻译：Finally, it consolidates the results to determine if the number was found.
 * </p>
 *
 * <p>
 * Example usage:
  * 翻译：Example usage:
 * 1. The program will output the generated array.
  * 1. The program will output the 生成d 数组.
 * 2. The user will be prompted to input a number to search for.
  * 翻译：2. The user will be prompted to input a number to search for.
 * 3. The program will display whether the number was found in the array.
  * 3. The program will display whether the number was found in the 数组.
 * </p>
 */
public final class LinearSearchThread {
    private LinearSearchThread() {
    }
}

/**
 * The Searcher class extends Thread and is responsible for searching for a specific
  * The Searcher 类 extends Thread and is responsible for searching for a specific
 * number in a segment of an array.
  * number in a segment of an 数组.
 */
class Searcher extends Thread {
    private final int[] arr; // The array to search in // The 数组 to search in
    private final int left; // Starting index of the segment // 翻译：Starting index of the segment
    private final int right; // Ending index of the segment // 翻译：Ending index of the segment
    private final int x; // The number to search for // 翻译：The number to search for
    private boolean found; // Result flag // 翻译：Result flag

    /**
     * Constructor to initialize the Searcher.
      * Constructor to 初始化 the Searcher.
     *
     * @param arr The array to search in
     * @param left The starting index of the segment
     * @param right The ending index of the segment
     * @param x The number to search for
     */
    Searcher(int[] arr, int left, int right, int x) {
        this.arr = arr;
        this.left = left;
        this.right = right;
        this.x = x;
    }

    /**
     * The run method for the thread, performing the linear search in its segment.
      * The run 方法 for the thread, performing the linear search in its segment.
     */
    @Override
    public void run() {
        int k = left;
        found = false;
        while (k < right && !found) {
            if (arr[k++] == x) {
                found = true;
            }
        }
    }

    /**
     * Returns whether the number was found in the segment.
      * 翻译：Returns whether the number was found in the segment.
     *
     * @return true if the number was found, false otherwise
     */
    boolean getResult() {
        return found;
    }
}
