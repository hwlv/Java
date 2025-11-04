package com.thealgorithms.datastructures.stacks;

import java.util.Stack;

/**
 * Provides methods to reverse a stack using recursion.
  * Provides 方法s to reverse a 栈 using 递归.
 *
 * <p>This class includes methods to reverse the order of elements in a stack
 * without using additional data structures. Elements are inserted at the bottom
  * without using additional data structures. Elements are 插入ed at the bottom
 * of the stack to achieve the reverse order.
  * of the 栈 to achieve the reverse order.
 *
 * <p>Example usage:
 * <pre>
 *     Stack<Integer> stack = new Stack<>();
  * Stack<Integer> 栈 = new Stack<>();
 *     stack.push(1);
  * 栈.push(1);
 *     stack.push(2);
  * 栈.push(2);
 *     stack.push(3);
  * 栈.push(3);
 *     ReverseStack.reverseStack(stack);
  * ReverseStack.reverseStack(栈);
 * </pre>
 * After calling {@code reverseStack(stack)}, the stack's order is reversed.
  * After calling {@code reverseStack(栈)}, the 栈's order is reversed.
 *
 * <p>This class is final and has a private constructor to prevent instantiation.
 *
 * @author Ishika Agarwal, 2021
 */
public final class ReverseStack {
    private ReverseStack() {
    }

    /**
     * Reverses the order of elements in the given stack using recursion.
      * Reverses the order of elements in the given 栈 using 递归.
     * Steps:
      * 翻译：Steps:
     * 1. Check if the stack is empty. If so, return.
      * 1. Check if the 栈 is empty. If so, 返回.
     * 2. Pop the top element from the stack.
      * 2. Pop the top element from the 栈.
     * 3. Recursively reverse the remaining stack.
      * 3. Recursively reverse the remaining 栈.
     * 4. Insert the originally popped element at the bottom of the reversed stack.
      * 4. Insert the originally popped element at the bottom of the reversed 栈.
     *
     * @param stack the stack to reverse; should not be null
     */
    public static void reverseStack(Stack<Integer> stack) {
        if (stack == null) {
            throw new IllegalArgumentException("Stack cannot be null");
        }
        if (stack.isEmpty()) {
            return;
        }

        int element = stack.pop();
        reverseStack(stack);
        insertAtBottom(stack, element);
    }

    /**
     * Inserts the specified element at the bottom of the stack.
      * Inserts the specified element at the bottom of the 栈.
     *
     * <p>This method is a helper for {@link #reverseStack(Stack)}.
     *
     * Steps:
      * 翻译：Steps:
     * 1. If the stack is empty, push the element and return.
      * 1. If the 栈 is empty, push the element and 返回.
     * 2. Remove the top element from the stack.
      * 2. Remove the top element from the 栈.
     * 3. Recursively insert the new element at the bottom of the stack.
      * 3. Recursively 插入 the new element at the bottom of the 栈.
     * 4. Push the removed element back onto the stack.
      * 4. Push the removed element back onto the 栈.
     *
     * @param stack the stack in which to insert the element; should not be null
     * @param element the element to insert at the bottom of the stack
     */
    private static void insertAtBottom(Stack<Integer> stack, int element) {
        if (stack.isEmpty()) {
            stack.push(element);
            return;
        }

        int topElement = stack.pop();
        insertAtBottom(stack, element);
        stack.push(topElement);
    }
}
