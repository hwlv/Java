package com.thealgorithms.strings;

import static java.util.Collections.emptyList;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class WordLadderTest {

    /**
     * Test 1:
      * 翻译：Test 1:
     * Input: beginWord = "hit", endWord = "cog", wordList =
      * 翻译：Input: beginWord = "hit", endWord = "cog", wordList =
     * ["hot","dot","dog","lot","log","cog"]
      * 翻译：["hot","dot","dog","lot","log","cog"]
     * Output: 5
      * 翻译：Output: 5
     * Explanation: One shortest transformation sequence is
      * Explanation: One shortest 转换ation sequence is
     * "hit" -> "hot" -> "dot" -> "dog" -> cog"
      * 翻译："hit" -> "hot" -> "dot" -> "dog" -> cog"
     * which is 5 words long.
      * 翻译：which is 5 words long.
     */
    @Test
    public void testWordLadder() {

        List<String> wordList1 = Arrays.asList("hot", "dot", "dog", "lot", "log", "cog");
        assertEquals(WordLadder.ladderLength("hit", "cog", wordList1), 5);
    }

    /**
     * Test 2:
      * 翻译：Test 2:
     * Input: beginWord = "hit", endWord = "cog", wordList =
      * 翻译：Input: beginWord = "hit", endWord = "cog", wordList =
     * ["hot","dot","dog","lot","log"]
      * 翻译：["hot","dot","dog","lot","log"]
     * Output: 0
      * 翻译：Output: 0
     * Explanation: The endWord "cog" is not in wordList,
      * 翻译：Explanation: The endWord "cog" is not in wordList,
     * therefore there is no valid transformation sequence.
      * therefore there is no valid 转换ation sequence.
     */
    @Test
    public void testWordLadder2() {

        List<String> wordList2 = Arrays.asList("hot", "dot", "dog", "lot", "log");
        assertEquals(WordLadder.ladderLength("hit", "cog", wordList2), 0);
    }

    /**
     * Test 3:
      * 翻译：Test 3:
     * Input: beginWord = "hit", endWord = "cog", wordList =
      * 翻译：Input: beginWord = "hit", endWord = "cog", wordList =
     * []
      * 翻译：[]
     * Output: 0
      * 翻译：Output: 0
     * Explanation: The wordList is empty (corner case),
      * 翻译：Explanation: The wordList is empty (corner case),
     * therefore there is no valid transformation sequence.
      * therefore there is no valid 转换ation sequence.
     */
    @Test
    public void testWordLadder3() {

        List<String> wordList3 = emptyList();
        assertEquals(WordLadder.ladderLength("hit", "cog", wordList3), 0);
    }

    @ParameterizedTest
    @CsvSource({"'a', 'c', 'b,c', 2", "'a', 'c', 'a', 0", "'a', 'a', 'a', 0", "'ab', 'cd', 'ad,bd,cd', 3", "'a', 'd', 'b,c,d', 2", "'a', 'd', 'b,c,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u,v,w,x,y,z,d', 2"})
    void testLadderLength(String beginWord, String endWord, String wordListStr, int expectedLength) {
        List<String> wordList = List.of(wordListStr.split(","));
        int result = WordLadder.ladderLength(beginWord, endWord, wordList);
        assertEquals(expectedLength, result);
    }
}
