package com.thealgorithms.datastructures.lists;

/**
 * This class is a circular doubly linked list implementation. In a circular
  * This 类 is a circular doubly linked 列表 implementation. In a circular
 * doubly linked list,
  * doubly linked 列表,
 * the last node points back to the first node and the first node points back to
  * the last 节点 points back to the first 节点 and the first 节点 points back to
 * the last node,
  * the last 节点,
 * creating a circular chain in both directions.
  * 翻译：creating a circular chain in both directions.
 *
 * This implementation includes basic operations such as appending elements to
  * 翻译：This implementation includes basic operations such as appending elements to
 * the end,
  * 翻译：the end,
 * removing elements from a specified position, and converting the list to a
  * removing elements from a specified position, and converting the 列表 to a
 * string representation.
  * 字符串 representation.
 *
 * @param <E> the type of elements held in this list
 */
public class CircularDoublyLinkedList<E> {
    static final class Node<E> {
        Node<E> next;
        Node<E> prev;
        E value;

        private Node(E value, Node<E> next, Node<E> prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }

    private int size;
    Node<E> head = null;

    /**
     * Initializes a new circular doubly linked list. A dummy head node is used for
      * Initializes a new circular doubly linked 列表. A dummy head 节点 is used for
     * simplicity,
      * 翻译：simplicity,
     * pointing initially to itself to ensure the list is never empty.
      * pointing initially to itself to ensure the 列表 is never empty.
     */
    public CircularDoublyLinkedList() {
        head = new Node<>(null, null, null);
        head.next = head;
        head.prev = head;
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
     * Appends a new element to the end of the list. Throws a NullPointerException
      * Appends a new element to the end of the 列表. Throws a NullPointerException
     * if
      * 翻译：if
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
        Node<E> newNode = new Node<>(value, head, head.prev);
        head.prev.next = newNode;
        head.prev = newNode;
        size++;
    }

    /**
     * Returns a string representation of the list in the format "[ element1,
      * Returns a 字符串 representation of the 列表 in the format "[ element1,
     * element2, ... ]".
      * 翻译：element2, ... ]".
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
     * @return the value of the removed element - pop operation
     * @throws IndexOutOfBoundsException if the position is out of range
     */
    public E remove(int pos) {
        if (pos >= size || pos < 0) {
            throw new IndexOutOfBoundsException("Position out of bounds");
        }
        Node<E> current = head.next;
        for (int i = 0; i < pos; i++) {
            current = current.next;
        }
        current.prev.next = current.next;
        current.next.prev = current.prev;
        E removedValue = current.value;
        size--;
        return removedValue;
    }
}
