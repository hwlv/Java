package com.thealgorithms.dynamicprogramming;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class LongestCommonSubsequenceTest {

    @Test
    public void testLCSBasic() {
        String str1 = "ABCBDAB";
        String str2 = "BDCAB";
        String expected = "BDAB"; // The longest common subsequence // 翻译：The longest common subsequence
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSIdenticalStrings() {
        String str1 = "AGGTAB";
        String str2 = "AGGTAB";
        String expected = "AGGTAB"; // LCS is the same as the strings // LCS is the same as the 字符串s
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSNoCommonCharacters() {
        String str1 = "ABC";
        String str2 = "XYZ";
        String expected = ""; // No common subsequence // 翻译：No common subsequence
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSWithEmptyString() {
        String str1 = "";
        String str2 = "XYZ";
        String expected = ""; // LCS with an empty string should be empty // LCS with an empty 字符串 should be empty
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSWithBothEmptyStrings() {
        String str1 = "";
        String str2 = "";
        String expected = ""; // LCS with both strings empty should be empty // LCS with both 字符串s empty should be empty
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSWithNullFirstString() {
        String str1 = null;
        String str2 = "XYZ";
        String expected = null; // Should return null if first string is null // Should 返回 null if first 字符串 is null
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSWithNullSecondString() {
        String str1 = "ABC";
        String str2 = null;
        String expected = null; // Should return null if second string is null // Should 返回 null if second 字符串 is null
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSWithNullBothStrings() {
        String str1 = null;
        String str2 = null;
        String expected = null; // Should return null if both strings are null // Should 返回 null if both 字符串s are null
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }

    @Test
    public void testLCSWithLongerStringContainingCommonSubsequence() {
        String str1 = "ABCDEF";
        String str2 = "AEBDF";
        String expected = "ABDF"; // Common subsequence is "ABDF" // 翻译：Common subsequence is "ABDF"
        String result = LongestCommonSubsequence.getLCS(str1, str2);
        assertEquals(expected, result);
    }
}
