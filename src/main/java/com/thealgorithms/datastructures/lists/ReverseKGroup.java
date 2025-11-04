package com.thealgorithms.datastructures.lists;

/**
 * The ReverseKGroup class provides functionality to reverse nodes in a
  * The ReverseKGroup 类 provides 函数ality to reverse 节点s in a
 * linked list in groups of k nodes.
  * linked 列表 in groups of k 节点s.
 * <p>
 * This algorithm follows the approach of reversing the linked list in segments of
  * This 算法 follows the approach of reversing the linked 列表 in segments of
 * size k. If the remaining nodes are fewer than k, they remain unchanged.
  * size k. If the remaining 节点s are fewer than k, they remain unchanged.
 * </p>
 * <p>
 * Example:
  * 翻译：Example:
 * Given a linked list: 1 -> 2 -> 3 -> 4 -> 5 and k = 3,
  * Given a linked 列表: 1 -> 2 -> 3 -> 4 -> 5 and k = 3,
 * the output will be: 3 -> 2 -> 1 -> 4 -> 5.
  * 翻译：the output will be: 3 -> 2 -> 1 -> 4 -> 5.
 * </p>
 * <p>
 * The implementation contains:
  * 翻译：The implementation contains:
 * - {@code length(SinglyLinkedListNode head)}: A method to calculate the length of the linked list.
  * - {@code length(SinglyLinkedListNode head)}: A 方法 to 计算 the length of the linked 列表.
 * - {@code reverse(SinglyLinkedListNode head, int count, int k)}: A helper method that reverses the nodes
  * - {@code reverse(SinglyLinkedListNode head, int count, int k)}: A helper 方法 that reverses the 节点s
 *   in the linked list in groups of k.
  * in the linked 列表 in groups of k.
 * - {@code reverseKGroup(SinglyLinkedListNode head, int k)}: The main method that initiates the reversal
  * - {@code reverseKGroup(SinglyLinkedListNode head, int k)}: The main 方法 that initiates the reversal
 *   process by calling the reverse method.
  * 处理 by calling the reverse 方法.
 * </p>
 * <p>
 * Complexity:
  * 翻译：Complexity:
 * <ul>
 *   <li>Time Complexity: O(n), where n is the number of nodes in the linked list.</li>
 *   <li>Space Complexity: O(1), as we are reversing in place.</li>
 * </ul>
 * </p>
 *
 * Author: Bama Charan Chhandogi (https://github.com/BamaCharanChhandogi)
 */
public class ReverseKGroup {

    /**
     * Calculates the length of the linked list.
      * Calculates the length of the linked 列表.
     *
     * @param head The head node of the linked list.
     * @return The total number of nodes in the linked list.
     */
    public int length(SinglyLinkedListNode head) {
        SinglyLinkedListNode curr = head;
        int count = 0;
        while (curr != null) {
            curr = curr.next;
            count++;
        }
        return count;
    }

    /**
     * Reverses the linked list in groups of k nodes.
      * Reverses the linked 列表 in groups of k 节点s.
     *
     * @param head The head node of the linked list.
     * @param count The remaining number of nodes.
     * @param k The size of the group to reverse.
     * @return The new head of the reversed linked list segment.
     */
    public SinglyLinkedListNode reverse(SinglyLinkedListNode head, int count, int k) {
        if (count < k) {
            return head;
        }
        SinglyLinkedListNode prev = null;
        int count1 = 0;
        SinglyLinkedListNode curr = head;
        SinglyLinkedListNode next = null;
        while (curr != null && count1 < k) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
            count1++;
        }

        if (next != null) {
            head.next = reverse(next, count - k, k);
        }
        return prev;
    }

    /**
     * Reverses the linked list in groups of k nodes.
      * Reverses the linked 列表 in groups of k 节点s.
     *
     * @param head The head node of the linked list.
     * @param k The size of the group to reverse.
     * @return The head of the modified linked list after reversal.
     */
    public SinglyLinkedListNode reverseKGroup(SinglyLinkedListNode head, int k) {
        int count = length(head);
        return reverse(head, count, k);
    }
}
