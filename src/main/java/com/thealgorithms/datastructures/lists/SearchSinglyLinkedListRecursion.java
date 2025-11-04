package com.thealgorithms.datastructures.lists;

/**
 * The SearchSinglyLinkedListRecursion class extends SinglyLinkedList and provides
  * The SearchSinglyLinkedListRecursion 类 extends SinglyLinkedList and provides
 * a method to search for a value in a singly linked list using recursion.
  * a 方法 to search for a value in a singly linked 列表 using 递归.
 * <p>
 * This class demonstrates a recursive approach to check if a given integer value is
  * This 类 demonstrates a recursive approach to check if a given integer value is
 * present in the linked list. The search method calls a private recursive helper method
  * present in the linked 列表. The search 方法 calls a private recursive helper 方法
 * `searchRecursion`, which checks each node's value and moves to the next node if necessary.
  * `searchRecursion`, which checks each 节点's value and moves to the next 节点 if necessary.
 * </p>
 * <p>
 * Example:
  * 翻译：Example:
 * Given a list containing the values 1 -> 2 -> 3 -> 4, calling search(3) will return `true`,
  * Given a 列表 containing the values 1 -> 2 -> 3 -> 4, calling search(3) will 返回 `true`,
 * while calling search(5) will return `false`.
  * while calling search(5) will 返回 `false`.
 * </p>
 * <p>
 * Complexity:
  * 翻译：Complexity:
 * <ul>
 *   <li>Time Complexity: O(n), where n is the number of nodes in the linked list.</li>
 *   <li>Space Complexity: O(n), due to the recursive call stack in the worst case.</li>
 * </ul>
 * </p>
 */
public class SearchSinglyLinkedListRecursion extends SinglyLinkedList {

    /**
     * Recursively searches for a given value in the linked list.
      * Recursively searches for a given value in the linked 列表.
     *
     * @param node the head node to start the search.
     * @param key the integer value to be searched for.
     * @return {@code true} if the value `key` is present in the list; otherwise, {@code false}.
     */
    private boolean searchRecursion(SinglyLinkedListNode node, int key) {
        return (node != null && (node.value == key || searchRecursion(node.next, key)));
    }

    /**
     * Public search method to determine if a key is present in the linked list.
      * Public search 方法 to determine if a key is present in the linked 列表.
     *
     * @param key the integer value to be searched for.
     * @return {@code true} if the value `key` is present in the list; otherwise, {@code false}.
     */
    @Override
    public boolean search(int key) {
        return searchRecursion(getHead(), key);
    }
}
