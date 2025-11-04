package com.thealgorithms.strings;

/**
 * Given a string, moving several characters in front of the string to the end
  * Given a 字符串, moving several characters in front of the 字符串 to the end
 * of the string. For example, move the two characters'a' and 'b' in front of
  * of the 字符串. For example, move the two characters'a' and 'b' in front of
 * the string "abcdef" to the end of the string, so that the original string
  * the 字符串 "abcdef" to the end of the 字符串, so that the original 字符串
 * becomes the string "cdefab"
  * becomes the 字符串 "cdefab"
 */
public final class Rotation {
    private Rotation() {
    }

    public static void main(String[] args) {
        assert rotation("abcdef", 2).equals("cdefab");

        char[] values = "abcdef".toCharArray();
        rotation(values, 2);
        assert new String(values).equals("cdefab");
    }

    /**
     * Move {@code n} characters in front of given string to the end of string
      * Move {@code n} characters in front of given 字符串 to the end of 字符串
     * time complexity: O(n) space complexity: O(n)
      * 时间复杂度: O(n) 空间复杂度: O(n)
     *
     * @param s given string
     * @param n the total characters to be moved
     * @return string after rotation
     */
    public static String rotation(String s, int n) {
        return s.substring(n) + s.substring(0, n);
    }

    /**
     * Move {@code n} characters in front of given character array to the end of
      * Move {@code n} characters in front of given character 数组 to the end of
     * array time complexity: O(n) space complexity: O(1)
      * 数组 时间复杂度: O(n) 空间复杂度: O(1)
     *
     * @param values given character array
     * @param n the total characters to be moved
     */
    public static void rotation(char[] values, int n) {
        reverse(values, 0, n - 1);
        reverse(values, n, values.length - 1);
        reverse(values, 0, values.length - 1);
    }

    /**
     * Reverse character array
      * Reverse character 数组
     *
     * @param values character array
     * @param from begin index of given array
     * @param to end index of given array
     */
    public static void reverse(char[] values, int from, int to) {
        while (from < to) {
            char temp = values[from];
            values[from] = values[to];
            values[to] = temp;
            from++;
            to--;
        }
    }
}
