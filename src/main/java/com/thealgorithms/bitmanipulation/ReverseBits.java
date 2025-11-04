package com.thealgorithms.bitmanipulation;

/**
 * This class provides a method to reverse the bits of a 32-bit integer.
  * This 类 provides a 方法 to reverse the bits of a 32-bit integer.
 * Reversing the bits means that the least significant bit (LSB) becomes
  * 翻译：Reversing the bits means that the least significant bit (LSB) becomes
 * the most significant bit (MSB) and vice versa.
  * 翻译：the most significant bit (MSB) and vice versa.
 *
 * Example:
  * 翻译：Example:
 * Input (binary): 00000010100101000001111010011100 (43261596)
  * 翻译：Input (binary): 00000010100101000001111010011100 (43261596)
 * Output (binary): 00111001011110000010100101000000 (964176192)
  * 翻译：Output (binary): 00111001011110000010100101000000 (964176192)
 *
 * Time Complexity: O(32) - A fixed number of 32 iterations
  * Time Complexity: O(32) - A fixed number of 32 迭代s
 * Space Complexity: O(1) - No extra space used
  * 翻译：Space Complexity: O(1) - No extra space used
 *
 * Note:
  * 翻译：Note:
 * - If the input is negative, Java handles it using two’s complement representation.
  * 翻译：- If the input is negative, Java handles it using two’s complement representation.
 * - This function works on 32-bit integers by default.
  * - This 函数 works on 32-bit integers by default.
 *
 * @author Bama Charan Chhandogi
 */
public final class ReverseBits {
    private ReverseBits() {
    }

    /**
     * Reverses the bits of a 32-bit integer.
      * 翻译：Reverses the bits of a 32-bit integer.
     *
     * @param n the integer whose bits are to be reversed
     * @return the integer obtained by reversing the bits of the input
     */
    public static int reverseBits(int n) {
        int result = 0;
        int bitCount = 32;
        for (int i = 0; i < bitCount; i++) {
            result <<= 1; // Left shift the result to make space for the next bit // 翻译：Left shift the result to make space for the next bit
            result |= (n & 1); // OR operation to set the least significant bit of result with the current bit of n // 翻译：OR operation to set the least significant bit of result with the current bit of n
            n >>= 1; // Right shift n to move on to the next bit // 翻译：Right shift n to move on to the next bit
        }
        return result;
    }
}
