package com.thealgorithms.datastructures.lists;

/**
 * This class is the nodes of the SinglyLinked List. They consist of a value and
  * This 类 is the 节点s of the SinglyLinked List. They consist of a value and
 * a pointer to the node after them.
  * a pointer to the 节点 after them.
 */
class SinglyLinkedListNode {

    int value;
    SinglyLinkedListNode next = null;

    SinglyLinkedListNode() {
    }

    /**
     * Constructor
      * 翻译：Constructor
     *
     * @param value Value to be put in the node
     */
    SinglyLinkedListNode(int value) {
        this(value, null);
    }

    /**
     * Constructor
      * 翻译：Constructor
     *
     * @param value Value to be put in the node
     * @param next Reference to the next node
     */
    SinglyLinkedListNode(int value, SinglyLinkedListNode next) {
        this.value = value;
        this.next = next;
    }
}
