package com.thealgorithms.strings;

import java.util.HashSet;
import java.util.Set;

/**
 * An isogram (also called heterogram or nonpattern word) is a word in which no
  * 翻译：An isogram (also called heterogram or nonpattern word) is a word in which no
 * letter of the word occurs more than once. Each character appears exactly
  * 翻译：letter of the word occurs more than once. Each character appears exactly
 * once.
  * 翻译：once.
 *
 * For example, the word "uncopyrightable" is the longest common English isogram
  * 翻译：For example, the word "uncopyrightable" is the longest common English isogram
 * with 15 unique letters. Other examples include "dermatoglyphics" (15
  * 翻译：with 15 unique letters. Other examples include "dermatoglyphics" (15
 * letters),
  * 翻译：letters),
 * "background" (10 letters), "python" (6 letters), and "keyboard" (8 letters).
  * 翻译："background" (10 letters), "python" (6 letters), and "keyboard" (8 letters).
 * But words like "hello" and "programming" are not isograms because some
  * 翻译：But words like "hello" and "programming" are not isograms because some
 * letters
  * 翻译：letters
 * appear multiple times ('l' appears twice in "hello", while 'r', 'm', 'g'
  * 翻译：appear multiple times ('l' appears twice in "hello", while 'r', 'm', 'g'
 * repeat
  * 翻译：repeat
 * in "programming").
  * 翻译：in "programming").
 *
 * Isograms are particularly valuable in creating substitution ciphers and are
  * 翻译：Isograms are particularly valuable in creating substitution ciphers and are
 * studied in recreational linguistics. A perfect pangram, which uses all 26
  * 翻译：studied in recreational linguistics. A perfect pangram, which uses all 26
 * letters
  * 翻译：letters
 * of the alphabet exactly once, is a special type of isogram.
  * 翻译：of the alphabet exactly once, is a special type of isogram.
 *
 * Reference from https://en.wikipedia.org/wiki/Heterogram_(literature)#Isograms
 */
public final class Isogram {
    /**
     * Private constructor to prevent instantiation of utility class.
      * Private constructor to prevent instantiation of utility 类.
     */
    private Isogram() {
    }

    /**
     * Checks if a string is an isogram using boolean array approach.
      * Checks if a 字符串 is an isogram using boolean 数组 approach.
     *
     * Time Complexity: O(n)
      * 翻译：Time Complexity: O(n)
     * Space Complexity: O(1)
      * 翻译：Space Complexity: O(1)
     *
     * @param str the input string
     * @return true if the string is an isogram, false otherwise
     * @throws IllegalArgumentException if the string contains non-alphabetic
     *                                  characters
      * 翻译：characters
     */
    public static boolean isAlphabeticIsogram(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException("Input contains non-alphabetic character: '" + ch + "'");
            }
        }

        boolean[] seenChars = new boolean[26];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int index = ch - 'a';
            if (seenChars[index]) {
                return false;
            }
            seenChars[index] = true;
        }
        return true;
    }

    /**
     * Checks if a string is an isogram using length comparison approach.
      * Checks if a 字符串 is an isogram using length comparison approach.
     * Time Complexity: O(n)
      * 翻译：Time Complexity: O(n)
     * Space Complexity: O(k) where k is the number of unique characters
      * 翻译：Space Complexity: O(k) where k is the number of unique characters
     *
     * @param str the input string
     * @return true if the string is an isogram, false otherwise
     */
    public static boolean isFullIsogram(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        str = str.toLowerCase();

        Set<Character> uniqueChars = new HashSet<>();
        for (char ch : str.toCharArray()) {
            uniqueChars.add(ch);
        }
        return uniqueChars.size() == str.length();
    }
}
