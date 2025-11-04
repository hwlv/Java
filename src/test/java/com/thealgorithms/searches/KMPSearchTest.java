package com.thealgorithms.searches;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class KMPSearchTest {

    @Test
    // valid test case / 有效的 测试用例
    public void kmpSearchTestLast() {
        String txt = "ABABDABACDABABCABAB";
        String pat = "ABABCABAB";
        KMPSearch kmpSearch = new KMPSearch();
        int value = kmpSearch.kmpSearch(pat, txt);
        System.out.println(value);
        assertEquals(value, 10);
    }

    @Test
    // valid test case / 有效的 测试用例
    public void kmpSearchTestFront() {
        String txt = "AAAAABAAABA";
        String pat = "AAAA";
        KMPSearch kmpSearch = new KMPSearch();
        int value = kmpSearch.kmpSearch(pat, txt);
        System.out.println(value);
        assertEquals(value, 0);
    }

    @Test
    // valid test case / 有效的 测试用例
    public void kmpSearchTestMiddle() {
        String txt = "AAACAAAAAC";
        String pat = "AAAA";
        KMPSearch kmpSearch = new KMPSearch();
        int value = kmpSearch.kmpSearch(pat, txt);
        System.out.println(value);
        assertEquals(value, 4);
    }

    @Test
    // valid test case / 有效的 测试用例
    public void kmpSearchTestNotFound() {
        String txt = "AAABAAAA";
        String pat = "AAAA";
        KMPSearch kmpSearch = new KMPSearch();
        int value = kmpSearch.kmpSearch(pat, txt);
        System.out.println(value);
        assertEquals(value, 4);
    }

    @Test
    // not valid test case / not 有效的 测试用例
    public void kmpSearchTest4() {
        String txt = "AABAAA";
        String pat = "AAAA";
        KMPSearch kmpSearch = new KMPSearch();
        int value = kmpSearch.kmpSearch(pat, txt);
        System.out.println(value);
        assertEquals(value, -1);
    }
}
