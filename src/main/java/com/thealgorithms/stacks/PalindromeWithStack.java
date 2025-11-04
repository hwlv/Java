package com.thealgorithms.stacks;

import java.util.LinkedList;

/**
 * A class that implements a palindrome checker using a stack.
  * A 类 that implements a palindrome checker using a 栈.
 * The stack is used to store the characters of the string,
  * The 栈 is used to store the characters of the 字符串,
 * which we will pop one-by-one to create the string in reverse.
  * which we will pop one-by-one to create the 字符串 in reverse.
 *
 * Reference: https://www.geeksforgeeks.org/check-whether-the-given-string-is-palindrome-using-stack/
 */
public class PalindromeWithStack {
    private LinkedList<Character> stack;

    /**
     * Constructs an empty stack that stores characters.
      * Constructs an empty 栈 that stores characters.
     */
    public PalindromeWithStack() {
        stack = new LinkedList<Character>();
    }

    /**
     * Check if the string is a palindrome or not.
      * Check if the 字符串 is a palindrome or not.
     * Convert all characters to lowercase and push them into a stack.
      * Convert all characters to lowercase and push them into a 栈.
     * At the same time, build a string
      * At the same time, build a 字符串
     * Next, pop from the stack and build the reverse string
      * Next, pop from the 栈 and build the reverse 字符串
     * Finally, compare these two strings
      * Finally, 比较 these two 字符串s
     *
     * @param string The string to check if it is palindrome or not.
     */
    public boolean checkPalindrome(String string) {
        // Create a StringBuilder to build the string from left to right
        StringBuilder stringBuilder = new StringBuilder(string.length());
        // Convert all characters to lowercase
        String lowercase = string.toLowerCase();

        // Iterate through the string
        for (int i = 0; i < lowercase.length(); ++i) {
            char c = lowercase.charAt(i);
            // Build the string from L->R
            stringBuilder.append(c);
            // Push to the stack
            stack.push(c);
        }

        // The stack contains the reverse order of the string
        StringBuilder reverseString = new StringBuilder(stack.size());
        // Until the stack is not empty
        while (!stack.isEmpty()) {
            // Build the string from R->L
            reverseString.append(stack.pop());
        }

        // Finally, compare the L->R string with the R->L string
        return reverseString.toString().equals(stringBuilder.toString());
    }
}
