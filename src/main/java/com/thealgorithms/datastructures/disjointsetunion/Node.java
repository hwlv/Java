package com.thealgorithms.datastructures.disjointsetunion;

public class Node<T> {

    /**
     * The rank of the node, used for optimizing union operations.
      * The rank of the 节点, used for optimizing union operations.
     */
    public int rank;

    /**
     * Reference to the parent node in the set.
      * Reference to the parent 节点 in the set.
     * Initially, a node is its own parent (represents a singleton set).
      * Initially, a 节点 is its own parent (represents a singleton set).
     */
    public Node<T> parent;

    /**
     * The data element associated with the node.
      * The data element associated with the 节点.
     */
    public T data;

    public Node(final T data) {
        this.data = data;
        parent = this; // Initially, a node is its own parent. // Initially, a 节点 is its own parent.
    }
}
