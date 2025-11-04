package com.thealgorithms.stacks;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

/**
 * A class that implements a stack using two queues.
  * A 类 that implements a 栈 using two 队列s.
 * This approach ensures that the stack's LIFO (Last In, First Out) behavior
  * This approach ensures that the 栈's LIFO (Last In, First Out) behavior
 * is maintained by utilizing two queues for storage.
  * is maintained by utilizing two 队列s for storage.
 * The mainQueue is used to store the elements of the stack, while the tempQueue
  * The mainQueue is used to store the elements of the 栈, while the tempQueue
 * is used to temporarily store elements during the push operation.
  * 翻译：is used to temporarily store elements during the push operation.
 */
public class StackUsingTwoQueues {

    private Queue<Integer> mainQueue;
    private Queue<Integer> tempQueue;

    /**
     * Constructs an empty stack using two queues.
      * Constructs an empty 栈 using two 队列s.
     */
    public StackUsingTwoQueues() {
        mainQueue = new LinkedList<>();
        tempQueue = new LinkedList<>();
    }

    /**
     * Pushes an element onto the top of the stack.
      * Pushes an element onto the top of the 栈.
     * The newly pushed element becomes the top of the stack.
      * The newly pushed element becomes the top of the 栈.
     *
     * @param item The element to be pushed onto the stack.
     */
    public void push(int item) {
        tempQueue.add(item);

        // Move all elements from the mainQueue to tempQueue to maintain LIFO order
        while (!mainQueue.isEmpty()) {
            tempQueue.add(mainQueue.remove());
        }

        // Swap the names of the two queues
        Queue<Integer> swap = mainQueue;
        mainQueue = tempQueue;
        tempQueue = swap; // tempQueue is now empty // 翻译：tempQueue is now empty
    }

    /**
     * Removes and returns the element at the top of the stack.
      * Removes and 返回s the element at the top of the 栈.
     * Throws an exception if the stack is empty.
      * Throws an 异常 if the 栈 is empty.
     *
     * @return The element at the top of the stack.
     * @throws NoSuchElementException if the stack is empty.
     */
    public int pop() {
        if (mainQueue.isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return mainQueue.remove();
    }

    /**
     * Returns the element at the top of the stack without removing it.
      * Returns the element at the top of the 栈 without removing it.
     * Returns null if the stack is empty.
      * Returns null if the 栈 is empty.
     *
     * @return The element at the top of the stack, or null if the stack is empty.
     */
    public Integer peek() {
        if (mainQueue.isEmpty()) {
            return null;
        }
        return mainQueue.peek();
    }

    /**
     * Returns true if the stack is empty.
      * Returns true if the 栈 is empty.
     *
     * @return true if the stack is empty; false otherwise.
     */
    public boolean isEmpty() {
        return mainQueue.isEmpty();
    }

    /**
     * Returns the number of elements in the stack.
      * Returns the number of elements in the 栈.
     *
     * @return The size of the stack.
     */
    public int size() {
        return mainQueue.size();
    }
}
