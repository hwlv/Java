package com.thealgorithms.datastructures.lists;
/**
 * Implements an algorithm to flatten a multilevel linked list.
  * Implements an 算法 to flatten a multilevel linked 列表.
 *
 * In this specific problem structure, each node has a `next` pointer (to the
  * In this specific problem structure, each 节点 has a `next` pointer (to the
 * next node at the same level) and a `child` pointer (which points to the head
  * next 节点 at the same level) and a `child` pointer (which points to the head
 * of another sorted linked list). The goal is to merge all these lists into a
  * of another sorted linked 列表). The goal is to merge all these 列表s into a
 * single, vertically sorted linked list using the `child` pointer.
  * single, vertically sorted linked 列表 using the `child` pointer.
 *
 * The approach is a recursive one that leverages a merge utility, similar to
  * 翻译：The approach is a recursive one that leverages a merge utility, similar to
 * the merge step in Merge Sort. It recursively flattens the list starting from
  * the merge step in 归并排序. It recursively flattens the 列表 starting from
 * the rightmost node and merges each node's child list with the already
  * the rightmost 节点 and merges each 节点's child 列表 with the already
 * flattened list to its right.
  * flattened 列表 to its right.
 * @see <a href="https://www.geeksforgeeks.org/flattening-a-linked-list/">GeeksforGeeks: Flattening a Linked List</a>
 */
public final class FlattenMultilevelLinkedList {
    /**
     * Private constructor to prevent instantiation of this utility class.
      * Private constructor to prevent instantiation of this utility 类.
     */
    private FlattenMultilevelLinkedList() {
    }
    /**
     * Node represents an element in the multilevel linked list. It contains the
      * Node represents an element in the multilevel linked 列表. It contains the
     * integer data, a reference to the next node at the same level, and a
      * integer data, a reference to the next 节点 at the same level, and a
     * reference to the head of a child list.
      * reference to the head of a child 列表.
     */
    static class Node {
        int data;
        Node next;
        Node child;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.child = null;
        }
    }

    /**
     * Merges two sorted linked lists (connected via the `child` pointer).
      * Merges two sorted linked 列表s (connected via the `child` pointer).
     * This is a helper function for the main flatten algorithm.
      * This is a helper 函数 for the main flatten 算法.
     *
     * @param a The head of the first sorted list.
     * @param b The head of the second sorted list.
     * @return The head of the merged sorted list.
     */
    private static Node merge(Node a, Node b) {
        // If one of the lists is empty, return the other.
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }

        Node result;

        // Choose the smaller value as the new head.
        if (a.data < b.data) {
            result = a;
            result.child = merge(a.child, b);
        } else {
            result = b;
            result.child = merge(a, b.child);
        }
        result.next = null; // Ensure the merged list has no `next` pointers. // Ensure the merged 列表 has no `next` pointers.
        return result;
    }

    /**
     * Flattens a multilevel linked list into a single sorted list.
      * Flattens a multilevel linked 列表 into a single sorted 列表.
     * The flattened list is connected using the `child` pointers.
      * The flattened 列表 is connected using the `child` pointers.
     *
     * @param head The head of the top-level list (connected via `next` pointers).
     * @return The head of the fully flattened and sorted list.
     */
    public static Node flatten(Node head) {
        // Base case: if the list is empty or has only one node, it's already flattened.
        if (head == null || head.next == null) {
            return head;
        }

        // Recursively flatten the list starting from the next node.
        head.next = flatten(head.next);

        // Now, merge the current list (head's child list) with the flattened rest of the list.
        head = merge(head, head.next);

        // Return the head of the fully merged list.
        return head;
    }
}
