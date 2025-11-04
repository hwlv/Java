package com.thealgorithms.stacks;

import java.util.Stack;

/**
 * A utility class that provides a method to sort a stack using recursion.
  * A utility 类 that provides a 方法 to sort a 栈 using 递归.
 * The elements are sorted in ascending order, with the largest element at the top.
  * 翻译：The elements are sorted in ascending order, with the largest element at the top.
 * This algorithm is implemented using only recursion and the original stack,
  * This 算法 is implemented using only 递归 and the original 栈,
 * without utilizing any additional data structures apart from the stack itself.
  * without utilizing any additional data structures apart from the 栈 itself.
 */
public final class SortStack {
    private SortStack() {
    }

    /**
     * Sorts the given stack in ascending order using recursion.
      * Sorts the given 栈 in ascending order using 递归.
     * The sorting is performed such that the largest element ends up on top of the stack.
      * The 排序 is performed such that the largest element ends up on top of the 栈.
     * This method modifies the original stack and does not return a new stack.
      * 此方法 modifies the original 栈 and does not 返回 a new 栈.
     *
     * The algorithm works as follows:
      * The 算法 works as follows:
     * 1. Remove the top element.
      * 翻译：1. Remove the top element.
     * 2. Recursively sort the remaining stack.
      * 2. Recursively sort the remaining 栈.
     * 3. Insert the removed element back into the sorted stack at the correct position.
      * 3. Insert the removed element back into the sorted 栈 at the correct position.
     *
     * @param stack The stack to be sorted, containing Integer elements.
     * @throws IllegalArgumentException if the stack contains `null` elements.
     */
    public static void sortStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int top = stack.pop();
        sortStack(stack);
        insertInSortedOrder(stack, top);
    }

    /**
     * Helper method to insert an element into the correct position in a sorted stack.
      * Helper 方法 to 插入 an element into the correct position in a sorted 栈.
     * This method is called recursively to place the given element into the stack
      * 此方法 is called recursively to place the given element into the 栈
     * such that the stack remains sorted in ascending order.
      * such that the 栈 remains sorted in ascending order.
     *
     * The element is inserted in such a way that all elements below it are smaller
      * The element is 插入ed in such a way that all elements below it are smaller
     * (if the stack is non-empty), and elements above it are larger, maintaining
      * (if the 栈 is non-empty), and elements above it are larger, maintaining
     * the ascending order.
      * 翻译：the ascending order.
     *
     * @param stack The stack in which the element needs to be inserted.
     * @param element The element to be inserted into the stack in sorted order.
     */
    private static void insertInSortedOrder(Stack<Integer> stack, int element) {
        if (stack.isEmpty() || element > stack.peek()) {
            stack.push(element);
            return;
        }

        int top = stack.pop();
        insertInSortedOrder(stack, element);
        stack.push(top);
    }
}
