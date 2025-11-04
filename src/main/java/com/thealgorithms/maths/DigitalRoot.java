package com.thealgorithms.maths;

/**
 * @author <a href="https://github.com/skmodi649">Suraj Kumar Modi</a>
 * You are given a number n. You need to find the digital root of n.
  * 翻译：You are given a number n. You need to find the digital root of n.
 * DigitalRoot of a number is the recursive sum of its digits until we get a single digit number.
  * 翻译：DigitalRoot of a number is the recursive sum of its digits until we get a single digit number.
 *
 * Test Case 1:
  * 翻译：Test Case 1:
 * Input:
  * 翻译：Input:
 * n = 1
  * 翻译：n = 1
 * Output:  1
  * 翻译：Output:  1
 * Explanation: Digital root of 1 is 1
  * 翻译：Explanation: Digital root of 1 is 1
 *
 * Test Case 2:
  * 翻译：Test Case 2:
 * Input:
  * 翻译：Input:
 * n = 99999
  * 翻译：n = 99999
 * Output: 9
  * 翻译：Output: 9
 * Explanation: Sum of digits of 99999 is 45
  * 翻译：Explanation: Sum of digits of 99999 is 45
 * which is not a single digit number, hence
  * 翻译：which is not a single digit number, hence
 * sum of digit of 45 is 9 which is a single
  * 翻译：sum of digit of 45 is 9 which is a single
 * digit number.
  * 翻译：digit number.
 * Algorithm :
  * 翻译：Algorithm :
 * Step 1 : Define a method digitalRoot(int n)
  * Step 1 : Define a 方法 digitalRoot(int n)
 * Step 2 : Define another method single(int n)
  * Step 2 : Define another 方法 single(int n)
 * Step 3 : digitalRoot(int n) method takes output of single(int n) as input
  * Step 3 : digitalRoot(int n) 方法 takes output of single(int n) as input
 * if(single(int n) <= 9)
  * 翻译：if(single(int n) <= 9)
 * return single(n)
  * 返回 single(n)
 * else
  * 翻译：else
 * return digitalRoot(single(n))
  * 返回 digitalRoot(single(n))
 * Step 4 : single(int n) calculates the sum of digits of number n recursively
  * Step 4 : single(int n) 计算s the sum of digits of number n recursively
 * if(n<=9)
  * 翻译：if(n<=9)
 * return n;
  * 返回 n;
 * else
  * 翻译：else
 * return (n%10) + (n/10)
  * 返回 (n%10) + (n/10)
 * Step 5 : In main method simply take n as input and then call digitalRoot(int n) function and
  * Step 5 : In main 方法 simply take n as input and then call digitalRoot(int n) 函数 and
 * print the result
  * 翻译：print the result
 */
final class DigitalRoot {
    private DigitalRoot() {
    }

    public static int digitalRoot(int n) {
        if (single(n) <= 9) { // If n is already single digit than simply call single method and // If n is already single digit than simply call single 方法 and
                              // return the value
            return single(n);
        } else {
            return digitalRoot(single(n));
        }
    }

    /**
     * Time Complexity: O((Number of Digits)^2) Auxiliary Space Complexity:
      * 翻译：Time Complexity: O((Number of Digits)^2) Auxiliary Space Complexity:
     * O(Number of Digits) Constraints: 1 <= n <= 10^7
      * 翻译：O(Number of Digits) Constraints: 1 <= n <= 10^7
     */

    // This function is used for finding the sum of the digits of number
    public static int single(int n) {
        if (n <= 9) { // if n becomes less than 10 than return n // if n becomes less than 10 than 返回 n
            return n;
        } else {
            return (n % 10) + single(n / 10); // n % 10 for extracting digits one by one // 翻译：n % 10 for extracting digits one by one
        }
    } // n / 10 is the number obtained after removing the digit one by one // 翻译：n / 10 is the number obtained after removing the digit one by one
    // The Sum of digits is stored in the Stack memory and then finally returned
}
