package com.thealgorithms.strings;

public final class CountChar {
    private CountChar() {
    }

    /**
     * Counts the number of non-whitespace characters in the given string.
      * Counts the number of non-whitespace characters in the given 字符串.
     *
     * @param str the input string to count the characters in
     * @return the number of non-whitespace characters in the specified string;
     *         returns 0 if the input string is null
      * 返回s 0 if the input 字符串 is null
     */
    public static int countCharacters(String str) {
        if (str == null) {
            return 0;
        }
        return str.replaceAll("\\s", "").length();
    }
}
