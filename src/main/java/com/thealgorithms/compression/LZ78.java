package com.thealgorithms.compression;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * An implementation of the Lempel-Ziv 78 (LZ78) compression algorithm.
  * An implementation of the Lempel-Ziv 78 (LZ78) compression 算法.
 * <p>
 * LZ78 is a dictionary-based lossless data compression algorithm. It processes
  * LZ78 is a dictionary-based lossless data compression 算法. It 处理es
 * input data sequentially, building a dictionary of phrases encountered so far.
  * 翻译：input data sequentially, building a dictionary of phrases encountered so far.
 * It outputs pairs (dictionary_index, next_character), representing
  * 翻译：It outputs pairs (dictionary_index, next_character), representing
 * the longest match found in the dictionary plus the character that follows it.
  * 翻译：the longest match found in the dictionary plus the character that follows it.
 * </p>
 * <p>
 * This implementation builds the dictionary dynamically during compression.
  * 翻译：This implementation builds the dictionary dynamically during compression.
 * The dictionary index 0 represents the empty string (no prefix).
  * The dictionary index 0 represents the empty 字符串 (no prefix).
 * </p>
 * <p>
 * Time Complexity: O(n) on average for compression and decompression, assuming
  * 翻译：Time Complexity: O(n) on average for compression and decompression, assuming
 * efficient dictionary lookups (using a HashMap), where n is the
  * 翻译：efficient dictionary lookups (using a HashMap), where n is the
 * length of the input string.
  * length of the input 字符串.
 * </p>
 * <p>
 * References:
  * 翻译：References:
 * <ul>
 * <li><a href="https://en.wikipedia.org/wiki/LZ77_and_LZ78#LZ78">Wikipedia: LZ78</a></li>
 * </ul>
 * </p>
 */
public final class LZ78 {

    /**
     * Special character used to mark end of stream when needed.
      * 翻译：Special character used to mark end of stream when needed.
     */
    private static final char END_OF_STREAM = '\u0000';

    /**
     * Private constructor to prevent instantiation of this utility class.
      * Private constructor to prevent instantiation of this utility 类.
     */
    private LZ78() {
    }

    /**
     * Represents a token in the LZ78 compressed output.
      * 翻译：Represents a token in the LZ78 compressed output.
     * Stores the index of the matching prefix in the dictionary and the next character.
      * 翻译：Stores the index of the matching prefix in the dictionary and the next character.
     * Index 0 represents the empty string (no prefix).
      * Index 0 represents the empty 字符串 (no prefix).
     */
    public record Token(int index, char nextChar) {
    }

    /**
     * A node in the dictionary trie structure.
      * A 节点 in the dictionary trie structure.
     * Each node represents a phrase and can have child nodes for extended phrases.
      * Each 节点 represents a phrase and can have child 节点s for extended phrases.
     */
    private static final class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        int index = -1; // -1 means not assigned yet // 翻译：-1 means not assigned yet
    }

    /**
     * Compresses the input text using the LZ78 algorithm.
      * Compresses the input text using the LZ78 算法.
     *
     * @param text The input string to compress. Must not be null.
     * @return A list of {@link Token} objects representing the compressed data.
     */
    public static List<Token> compress(String text) {
        if (text == null || text.isEmpty()) {
            return new ArrayList<>();
        }

        List<Token> compressedOutput = new ArrayList<>();
        TrieNode root = new TrieNode();
        int nextDictionaryIndex = 1;

        TrieNode currentNode = root;
        int lastMatchedIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);

            if (currentNode.children.containsKey(currentChar)) {
                currentNode = currentNode.children.get(currentChar);
                lastMatchedIndex = currentNode.index;
            } else {
                // Output: (index of longest matching prefix, current character)
                compressedOutput.add(new Token(lastMatchedIndex, currentChar));

                TrieNode newNode = new TrieNode();
                newNode.index = nextDictionaryIndex++;
                currentNode.children.put(currentChar, newNode);

                currentNode = root;
                lastMatchedIndex = 0;
            }
        }

        // Handle remaining phrase at end of input
        if (currentNode != root) {
            compressedOutput.add(new Token(lastMatchedIndex, END_OF_STREAM));
        }

        return compressedOutput;
    }

    /**
     * Decompresses a list of LZ78 tokens back into the original string.
      * Decompresses a 列表 of LZ78 tokens back into the original 字符串.
     *
     * @param compressedData The list of {@link Token} objects. Must not be null.
     * @return The original, uncompressed string.
     */
    public static String decompress(List<Token> compressedData) {
        if (compressedData == null || compressedData.isEmpty()) {
            return "";
        }

        StringBuilder decompressedText = new StringBuilder();
        Map<Integer, String> dictionary = new HashMap<>();
        int nextDictionaryIndex = 1;

        for (Token token : compressedData) {
            String prefix = (token.index == 0) ? "" : dictionary.get(token.index);

            if (token.nextChar == END_OF_STREAM) {
                decompressedText.append(prefix);
            } else {
                String currentPhrase = prefix + token.nextChar;
                decompressedText.append(currentPhrase);
                dictionary.put(nextDictionaryIndex++, currentPhrase);
            }
        }

        return decompressedText.toString();
    }
}
