package com.thealgorithms.datastructures.lists;

/**
 * CountSinglyLinkedListRecursion extends a singly linked list to include a
  * CountSinglyLinkedListRecursion extends a singly linked 列表 to include a
 * recursive count method, which calculates the number of nodes in the list.
  * recursive count 方法, which 计算s the number of 节点s in the 列表.
 */
public class CountSinglyLinkedListRecursion extends SinglyLinkedList {

    /**
     * Recursively calculates the number of nodes in the list.
      * Recursively 计算s the number of 节点s in the 列表.
     *
     * @param head the head node of the list segment being counted.
     * @return the count of nodes from the given head node onward.
     */
    private int countRecursion(SinglyLinkedListNode head) {
        return head == null ? 0 : 1 + countRecursion(head.next);
    }

    /**
     * Returns the total number of nodes in the list by invoking the recursive
      * Returns the total number of 节点s in the 列表 by invoking the recursive
     * count helper method.
      * count helper 方法.
     *
     * @return the total node count in the list.
     */
    @Override
    public int count() {
        return countRecursion(getHead());
    }
}
