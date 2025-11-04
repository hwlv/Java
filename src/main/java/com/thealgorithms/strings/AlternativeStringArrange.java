package com.thealgorithms.strings;

/**
 * This class provides a method to arrange two strings by alternating their characters.
  * This 类 provides a 方法 to arrange two 字符串s by alternating their characters.
 * If one string is longer, the remaining characters of the longer string are appended at the end.
  * If one 字符串 is longer, the remaining characters of the longer 字符串 are appended at the end.
 * <p>
 * Example:
  * 翻译：Example:
 * Input: "abc", "12345"
  * 翻译：Input: "abc", "12345"
 * Output: "a1b2c345"
  * 翻译：Output: "a1b2c345"
 * <p>
 * Input: "abcd", "12"
  * 翻译：Input: "abcd", "12"
 * Output: "a1b2cd"
  * 翻译：Output: "a1b2cd"
 *
 * @author Milad Sadeghi
 */
public final class AlternativeStringArrange {

    // Private constructor to prevent instantiation
    private AlternativeStringArrange() {
    }

    /**
     * Arranges two strings by alternating their characters.
      * Arranges two 字符串s by alternating their characters.
     *
     * @param firstString  the first input string
     * @param secondString the second input string
     * @return a new string with characters from both strings arranged alternately
     */
    public static String arrange(String firstString, String secondString) {
        StringBuilder result = new StringBuilder();
        int length1 = firstString.length();
        int length2 = secondString.length();
        int minLength = Math.min(length1, length2);

        for (int i = 0; i < minLength; i++) {
            result.append(firstString.charAt(i));
            result.append(secondString.charAt(i));
        }

        if (length1 > length2) {
            result.append(firstString.substring(minLength));
        } else if (length2 > length1) {
            result.append(secondString.substring(minLength));
        }

        return result.toString();
    }
}
