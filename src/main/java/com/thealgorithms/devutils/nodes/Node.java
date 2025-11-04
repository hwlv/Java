package com.thealgorithms.devutils.nodes;

/**
 * Base class for any node implementation which contains a generic type
  * Base 类 for any 节点 implementation which contains a generic type
 * variable.
  * 翻译：variable.
 *
 * All known subclasses: {@link TreeNode}, {@link SimpleNode}.
  * All known sub类es: {@link TreeNode}, {@link SimpleNode}.
 *
 * @param <E> The type of the data held in the Node.
 *
 * @author <a href="https://github.com/aitorfi">aitorfi</a>
 */
public abstract class Node<E> {

    /**
     * Generic type data stored in the Node.
      * 翻译：Generic type data stored in the Node.
     */
    private E data;

    /**
     * Empty constructor.
      * 翻译：Empty constructor.
     */
    public Node() {
    }

    /**
     * Initializes the Nodes' data.
      * 翻译：Initializes the Nodes' data.
     *
     * @param data Value to which data will be initialized.
     */
    public Node(E data) {
        this.data = data;
    }

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }
}
