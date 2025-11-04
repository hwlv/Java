package com.thealgorithms.datastructures.lists;

/**
 * This class is a circular singly linked list implementation. In a circular linked list,
  * This 类 is a circular singly linked 列表 implementation. In a circular linked 列表,
 * the last node points back to the first node, creating a circular chain.
  * the last 节点 points back to the first 节点, creating a circular chain.
 *
 * <p>This implementation includes basic operations such as appending elements
 * to the end, removing elements from a specified position, and converting
  * 翻译：to the end, removing elements from a specified position, and converting
 * the list to a string representation.
  * the 列表 to a 字符串 representation.
 *
 * @param <E> the type of elements held in this list
 */
@SuppressWarnings("rawtypes")
public class CircleLinkedList<E> {

    /**
     * A static nested class representing a node in the circular linked list.
      * A static nested 类 representing a 节点 in the circular linked 列表.
     *
     * @param <E> the type of element stored in the node
     */
    static final class Node<E> {

        Node<E> next;
        E value;

        private Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }

    private int size;
    Node<E> head = null;
    private Node<E> tail;

    /**
     * Initializes a new circular linked list. A dummy head node is used for simplicity,
      * Initializes a new circular linked 列表. A dummy head 节点 is used for simplicity,
     * pointing initially to itself to ensure the list is never empty.
      * pointing initially to itself to ensure the 列表 is never empty.
     */
    public CircleLinkedList() {
        head = new Node<>(null, head);
        tail = head;
        size = 0;
    }

    /**
     * Returns the current size of the list.
      * Returns the current size of the 列表.
     *
     * @return the number of elements in the list
     */
    public int getSize() {
        return size;
    }

    /**
     * Appends a new element to the end of the list. Throws a NullPointerException if
      * Appends a new element to the end of the 列表. Throws a NullPointerException if
     * a null value is provided.
      * 翻译：a null value is provided.
     *
     * @param value the value to append to the list
     * @throws NullPointerException if the value is null
     */
    public void append(E value) {
        if (value == null) {
            throw new NullPointerException("Cannot add null element to the list");
        }
        if (tail == null) {
            tail = new Node<>(value, head);
            head.next = tail;
        } else {
            tail.next = new Node<>(value, head);
            tail = tail.next;
        }
        size++;
    }

    /**
     * Returns a string representation of the list in the format "[ element1, element2, ... ]".
      * Returns a 字符串 representation of the 列表 in the format "[ element1, element2, ... ]".
     * An empty list is represented as "[]".
      * An empty 列表 is represented as "[]".
     *
     * @return the string representation of the list
     */
    public String toString() {
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[ ");
        Node<E> current = head.next;
        while (current != head) {
            sb.append(current.value);
            if (current.next != head) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append(" ]");
        return sb.toString();
    }

    /**
     * Removes and returns the element at the specified position in the list.
      * Removes and 返回s the element at the specified position in the 列表.
     * Throws an IndexOutOfBoundsException if the position is invalid.
      * 翻译：Throws an IndexOutOfBoundsException if the position is invalid.
     *
     * @param pos the position of the element to remove
     * @return the value of the removed element
     * @throws IndexOutOfBoundsException if the position is out of range
     */
    public E remove(int pos) {
        if (pos >= size || pos < 0) {
            throw new IndexOutOfBoundsException("Position out of bounds");
        }

        Node<E> before = head;
        for (int i = 1; i <= pos; i++) {
            before = before.next;
        }
        Node<E> destroy = before.next;
        E saved = destroy.value;
        before.next = destroy.next;

        if (destroy == tail) {
            tail = before;
        }
        destroy = null;
        size--;
        return saved;
    }
}
