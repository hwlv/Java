package com.thealgorithms.datastructures.queues;

import java.util.NoSuchElementException;
import java.util.Stack;

/**
 * A queue implementation using two stacks. This class provides methods to
  * A 队列 implementation using two 栈s. This 类 provides 方法s to
 * enqueue (add) elements to the end of the queue and dequeue (remove)
  * en队列 (add) elements to the end of the 队列 and de队列 (remove)
 * elements from the front, while utilizing two internal stacks to manage
  * elements from the front, while utilizing two internal 栈s to manage
 * the order of elements.
  * 翻译：the order of elements.
 *
 * @param <T> The type of elements held in this queue.
 */
@SuppressWarnings("unchecked")
public class QueueByTwoStacks<T> {

    private final Stack<T> enqueueStk;
    private final Stack<T> dequeueStk;

    /**
     * Constructor that initializes two empty stacks for the queue.
      * Constructor that 初始化s two empty 栈s for the 队列.
     * The `enqueueStk` is used to push elements when enqueuing, and
      * The `en队列Stk` is used to push elements when enqueuing, and
     * the `dequeueStk` is used to pop elements when dequeuing.
      * the `de队列Stk` is used to pop elements when dequeuing.
     */
    public QueueByTwoStacks() {
        enqueueStk = new Stack<>();
        dequeueStk = new Stack<>();
    }

    /**
     * Adds an element to the end of the queue. This method pushes the element
      * Adds an element to the end of the 队列. 此方法 pushes the element
     * onto the `enqueueStk`.
      * onto the `en队列Stk`.
     *
     * @param item The element to be added to the queue.
     */
    public void put(T item) {
        enqueueStk.push(item);
    }

    /**
     * Removes and returns the element at the front of the queue.
      * Removes and 返回s the element at the front of the 队列.
     * If `dequeueStk` is empty, it transfers all elements from
      * If `de队列Stk` is empty, it transfers all elements from
     * `enqueueStk` to `dequeueStk` to maintain the correct FIFO
      * `en队列Stk` to `de队列Stk` to maintain the correct FIFO
     * (First-In-First-Out) order before popping.
      * 翻译：(First-In-First-Out) order before popping.
     *
     * @return The element at the front of the queue.
     * @throws NoSuchElementException If the queue is empty.
     */
    public T get() {
        if (dequeueStk.isEmpty()) {
            while (!enqueueStk.isEmpty()) {
                dequeueStk.push(enqueueStk.pop());
            }
        }
        if (dequeueStk.isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return dequeueStk.pop();
    }

    /**
     * Returns the total number of elements currently in the queue.
      * Returns the total number of elements currently in the 队列.
     * This is the sum of the sizes of both stacks.
      * This is the sum of the sizes of both 栈s.
     *
     * @return The number of elements in the queue.
     */
    public int size() {
        return enqueueStk.size() + dequeueStk.size();
    }

    /**
     * Returns a string representation of the queue, showing the elements
      * Returns a 字符串 representation of the 队列, showing the elements
     * in the correct order (from front to back).
      * 翻译：in the correct order (from front to back).
     * The `dequeueStk` is first cloned, and then all elements from the
      * The `de队列Stk` is first cloned, and then all elements from the
     * `enqueueStk` are added to the cloned stack in reverse order to
      * `en队列Stk` are added to the cloned 栈 in reverse order to
     * represent the queue accurately.
      * represent the 队列 accurately.
     *
     * @return A string representation of the queue.
     */
    @Override
    public String toString() {
        Stack<T> tempStack = (Stack<T>) dequeueStk.clone();
        while (!enqueueStk.isEmpty()) {
            tempStack.push(enqueueStk.pop());
        }
        return "Queue(" + tempStack + ")";
    }
}
