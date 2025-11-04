package com.thealgorithms.datastructures.trees;

import java.util.HashMap;

/**
 * Represents a Trie Node that stores a character and pointers to its children.
  * 翻译：Represents a Trie Node that stores a character and pointers to its children.
 * Each node has a hashmap which can point to all possible characters.
  * Each 节点 has a hashmap which can point to all possible characters.
 * Each node also has a boolean value to indicate if it is the end of a word.
  * Each 节点 also has a boolean value to indicate if it is the end of a word.
 */
class TrieNode {
    char value;
    HashMap<Character, TrieNode> child;
    boolean end;

    /**
     * Constructor to initialize a TrieNode with an empty hashmap
      * Constructor to 初始化 a TrieNode with an empty hashmap
     * and set end to false.
      * 翻译：and set end to false.
     */
    TrieNode(char value) {
        this.value = value;
        this.child = new HashMap<>();
        this.end = false;
    }
}

/**
 * Trie Data structure implementation without any libraries.
  * 翻译：Trie Data structure implementation without any libraries.
 * <p>
 * The Trie (also known as a prefix tree) is a special tree-like data structure
  * The Trie (also known as a prefix 树) is a special 树-like data structure
 * that is used to store a dynamic set or associative array where the keys are
  * that is used to store a dynamic set or associative 数组 where the keys are
 * usually strings. It is highly efficient for prefix-based searches.
  * usually 字符串s. It is highly efficient for prefix-based searches.
 * <p>
 * This implementation supports basic Trie operations like insertion, search,
  * This implementation supports basic Trie operations like 插入ion, search,
 * and deletion.
  * 翻译：and deletion.
 * <p>
 * Each node of the Trie represents a character and has child nodes for each
  * Each 节点 of the Trie represents a character and has child 节点s for each
 * possible character.
  * 翻译：possible character.
 *
 * @author <a href="https://github.com/dheeraj92">Dheeraj Kumar Barnwal</a>
 * @author <a href="https://github.com/sailok">Sailok Chinta</a>
 */

public class Trie {
    private static final char ROOT_NODE_VALUE = '*';

    private final TrieNode root;

    /**
     * Constructor to initialize the Trie.
      * Constructor to 初始化 the Trie.
     * The root node is created but doesn't represent any character.
      * The root 节点 is created but doesn't represent any character.
     */
    public Trie() {
        root = new TrieNode(ROOT_NODE_VALUE);
    }

    /**
     * Inserts a word into the Trie.
      * 翻译：Inserts a word into the Trie.
     * <p>
     * The method traverses the Trie from the root, character by character, and adds
      * The 方法 traverses the Trie from the root, character by character, and adds
     * nodes if necessary. It marks the last node of the word as an end node.
      * 节点s if necessary. It marks the last 节点 of the word as an end 节点.
     *
     * @param word The word to be inserted into the Trie.
     */
    public void insert(String word) {
        TrieNode currentNode = root;
        for (int i = 0; i < word.length(); i++) {
            TrieNode node = currentNode.child.getOrDefault(word.charAt(i), null);

            if (node == null) {
                node = new TrieNode(word.charAt(i));
                currentNode.child.put(word.charAt(i), node);
            }
            currentNode = node;
        }

        currentNode.end = true;
    }

    /**
     * Searches for a word in the Trie.
      * 翻译：Searches for a word in the Trie.
     * <p>
     * This method traverses the Trie based on the input word and checks whether
      * 此方法 traverses the Trie based on the input word and checks whether
     * the word exists. It returns true if the word is found and its end flag is
      * the word exists. It 返回s true if the word is found and its end flag is
     * true.
      * 翻译：true.
     *
     * @param word The word to search in the Trie.
     * @return true if the word exists in the Trie, false otherwise.
     */
    public boolean search(String word) {
        TrieNode currentNode = root;
        for (int i = 0; i < word.length(); i++) {
            TrieNode node = currentNode.child.getOrDefault(word.charAt(i), null);

            if (node == null) {
                return false;
            }
            currentNode = node;
        }

        return currentNode.end;
    }

    /**
     * Deletes a word from the Trie.
      * 翻译：Deletes a word from the Trie.
     * <p>
     * The method traverses the Trie to find the word and marks its end flag as
      * The 方法 traverses the Trie to find the word and marks its end flag as
     * false.
      * 翻译：false.
     * It returns true if the word was successfully deleted, false if the word
      * It 返回s true if the word was successfully 删除d, false if the word
     * wasn't found.
      * 翻译：wasn't found.
     *
     * @param word The word to be deleted from the Trie.
     * @return true if the word was found and deleted, false if it was not found.
     */
    public boolean delete(String word) {
        TrieNode currentNode = root;
        for (int i = 0; i < word.length(); i++) {
            TrieNode node = currentNode.child.getOrDefault(word.charAt(i), null);
            if (node == null) {
                return false;
            }

            currentNode = node;
        }

        if (currentNode.end) {
            currentNode.end = false;
            return true;
        }

        return false;
    }

    /**
     * Counts the number of words in the trie
      * 翻译：Counts the number of words in the trie
     *<p>
     * The method traverses the Trie and counts the number of words.
      * The 方法 traverses the Trie and counts the number of words.
     *
     * @return count of words
     */
    public int countWords() {
        return countWords(root);
    }

    private int countWords(TrieNode node) {
        if (node == null) {
            return 0;
        }

        int count = 0;
        if (node.end) {
            count++;
        }

        for (TrieNode child : node.child.values()) {
            count += countWords(child);
        }

        return count;
    }

    /**
     * Check if the prefix exists in the trie
      * 翻译：Check if the prefix exists in the trie
     *
     * @param prefix the prefix to be checked in the Trie
     * @return true / false depending on the prefix if exists in the Trie
     */
    public boolean startsWithPrefix(String prefix) {
        TrieNode currentNode = root;

        for (int i = 0; i < prefix.length(); i++) {
            TrieNode node = currentNode.child.getOrDefault(prefix.charAt(i), null);
            if (node == null) {
                return false;
            }

            currentNode = node;
        }

        return true;
    }

    /**
     * Count the number of words starting with the given prefix in the trie
      * 翻译：Count the number of words starting with the given prefix in the trie
     *
     * @param prefix the prefix to be checked in the Trie
     * @return count of words
     */
    public int countWordsWithPrefix(String prefix) {
        TrieNode currentNode = root;

        for (int i = 0; i < prefix.length(); i++) {
            TrieNode node = currentNode.child.getOrDefault(prefix.charAt(i), null);
            if (node == null) {
                return 0;
            }

            currentNode = node;
        }

        return countWords(currentNode);
    }
}
