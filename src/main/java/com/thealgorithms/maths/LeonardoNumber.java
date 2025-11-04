package com.thealgorithms.maths;

/**
 * Utility class for calculating Leonardo Numbers.
  * Utility 类 for calculating Leonardo Numbers.
 * <p>
 * Leonardo numbers are a sequence of numbers defined by the recurrence:
  * 翻译：Leonardo numbers are a sequence of numbers defined by the recurrence:
 * L(n) = L(n-1) + L(n-2) + 1, with L(0) = 1 and L(1) = 1
  * 翻译：L(n) = L(n-1) + L(n-2) + 1, with L(0) = 1 and L(1) = 1
 * <p>
 * The sequence begins: 1, 1, 3, 5, 9, 15, 25, 41, 67, 109, 177, ...
  * 翻译：The sequence begins: 1, 1, 3, 5, 9, 15, 25, 41, 67, 109, 177, ...
 * <p>
 * This class provides both a recursive implementation and an optimized
  * This 类 provides both a recursive implementation and an optimized
 * iterative
  * 翻译：iterative
 * implementation for calculating Leonardo numbers.
  * 翻译：implementation for calculating Leonardo numbers.
 *
 * @see <a href="https://en.wikipedia.org/wiki/Leonardo_number">Leonardo Number
 *      - Wikipedia</a>
 * @see <a href="https://oeis.org/A001595">OEIS A001595</a>
 */
public final class LeonardoNumber {
    private LeonardoNumber() {
    }

    /**
     * Calculates the nth Leonardo Number using recursion.
      * Calculates the nth Leonardo Number using 递归.
     * <p>
     * Time Complexity: O(2^n) - exponential due to repeated calculations
      * 翻译：Time Complexity: O(2^n) - exponential due to repeated calculations
     * Space Complexity: O(n) - due to recursion stack
      * Space Complexity: O(n) - due to 递归 栈
     * <p>
     * Note: This method is not recommended for large values of n due to exponential
      * Note: 此方法 is not recommended for large values of n due to exponential
     * time complexity.
      * 时间复杂度.
     * Consider using {@link #leonardoNumberIterative(int)} for better performance.
      * 翻译：Consider using {@link #leonardoNumberIterative(int)} for better performance.
     *
     * @param n the index of the Leonardo Number to calculate (must be non-negative)
     * @return the nth Leonardo Number
     * @throws IllegalArgumentException if n is negative
     */
    public static int leonardoNumber(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Input must be non-negative. Received: " + n);
        }
        if (n == 0 || n == 1) {
            return 1;
        }
        return leonardoNumber(n - 1) + leonardoNumber(n - 2) + 1;
    }

    /**
     * Calculates the nth Leonardo Number using an iterative approach.
      * 翻译：Calculates the nth Leonardo Number using an iterative approach.
     * <p>
     * This method provides better performance than the recursive version for large
      * 此方法 provides better performance than the recursive 版本 for large
     * values of n.
      * 翻译：values of n.
     * <p>
     * Time Complexity: O(n)
      * 翻译：Time Complexity: O(n)
     * Space Complexity: O(1)
      * 翻译：Space Complexity: O(1)
     *
     * @param n the index of the Leonardo Number to calculate (must be non-negative)
     * @return the nth Leonardo Number
     * @throws IllegalArgumentException if n is negative
     */
    public static int leonardoNumberIterative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Input must be non-negative. Received: " + n);
        }
        if (n == 0 || n == 1) {
            return 1;
        }

        int previous = 1;
        int current = 1;

        for (int i = 2; i <= n; i++) {
            int next = current + previous + 1;
            previous = current;
            current = next;
        }

        return current;
    }
}
