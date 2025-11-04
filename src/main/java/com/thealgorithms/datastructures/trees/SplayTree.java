package com.thealgorithms.datastructures.trees;

import java.util.LinkedList;
import java.util.List;

/**
 * Implementation of a Splay Tree data structure.
  * 翻译：Implementation of a Splay Tree data structure.
 *
 * A splay tree is a self-adjusting binary search tree with the additional
  * A splay 树 is a self-adjusting binary search 树 with the additional
 * property
  * 翻译：property
 * that recently accessed elements are quick to access again. It performs basic
  * 翻译：that recently accessed elements are quick to access again. It performs basic
 * operations such as insertion, deletion, and searching in O(log n) amortized
  * operations such as 插入ion, deletion, and searching in O(log n) amortized
 * time,
  * 翻译：time,
 * where n is the number of elements in the tree.
  * where n is the number of elements in the 树.
 *
 * The key feature of splay trees is the splay operation, which moves a node
  * The key feature of splay 树s is the splay operation, which moves a 节点
 * closer
  * 翻译：closer
 * to the root of the tree when it is accessed. This operation helps to maintain
  * to the root of the 树 when it is accessed. This operation helps to maintain
 * good balance and improves the overall performance of the tree. After
  * good balance and improves the overall performance of the 树. After
 * performing
  * 翻译：performing
 * a splay operation, the accessed node becomes the new root of the tree.
  * a splay operation, the accessed 节点 becomes the new root of the 树.
 *
 * Splay trees have applications in various areas, including caching, network
  * Splay 树s have applications in various areas, including caching, network
 * routing,
  * 翻译：routing,
 * and dynamic optimality analysis.
  * 翻译：and dynamic optimality analysis.
 */
public class SplayTree {
    public static final TreeTraversal PRE_ORDER = new PreOrderTraversal();
    public static final TreeTraversal IN_ORDER = new InOrderTraversal();
    public static final TreeTraversal POST_ORDER = new PostOrderTraversal();

    private Node root;

    /**
     * Checks if the tree is empty.
      * Checks if the 树 is empty.
     *
     * @return True if the tree is empty, otherwise false.
     */
    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Insert a key into the SplayTree.
      * 翻译：Insert a key into the SplayTree.
     *
     * @param key The key to insert.
     */
    public void insert(final int key) {
        root = insertRec(root, key);
        root = splay(root, key);
    }

    /**
     * Search for a key in the SplayTree.
      * 翻译：Search for a key in the SplayTree.
     *
     * @param key The key to search for.
     * @return True if the key is found, otherwise false.
     */
    public boolean search(int key) {
        root = splay(root, key);
        return root != null && root.key == key;
    }

    /**
     * Deletes a key from the SplayTree.
      * 翻译：Deletes a key from the SplayTree.
     *
     * @param key The key to delete.
     * @throws IllegalArgumentException If the tree is empty.
     */
    public void delete(final int key) {
        if (isEmpty()) {
            throw new EmptyTreeException("Cannot delete from an empty tree");
        }

        root = splay(root, key);

        if (root.key != key) {
            return;
        }

        if (root.left == null) {
            root = root.right;
        } else {
            Node temp = root;
            root = splay(root.left, findMax(root.left).key);
            root.right = temp.right;
        }
    }

    /**
     * Perform a traversal of the SplayTree.
      * 翻译：Perform a traversal of the SplayTree.
     *
     * @param traversal The type of traversal method.
     * @return A list containing the keys in the specified traversal order.
     */
    public List<Integer> traverse(TreeTraversal traversal) {
        List<Integer> result = new LinkedList<>();
        traversal.traverse(root, result);
        return result;
    }

    /**
     * Finds the node with the maximum key in a given subtree.
      * Finds the 节点 with the maximum key in a given sub树.
     *
     * <p>
     * This method traverses the right children of the subtree until it finds the
      * 此方法 traverses the right children of the sub树 until it finds the
     * rightmost node, which contains the maximum key.
      * rightmost 节点, which contains the maximum key.
     * </p>
     *
     * @param root The root node of the subtree.
     * @return The node with the maximum key in the subtree.
     */
    private Node findMax(Node root) {
        while (root.right != null) {
            root = root.right;
        }
        return root;
    }

    /**
     * Zig operation.
      * 翻译：Zig operation.
     *
     * <p>
     * The zig operation is used to perform a single rotation on a node to move it
      * The zig operation is used to perform a single rotation on a 节点 to move it
     * closer to
      * 翻译：closer to
     * the root of the tree. It is typically applied when the node is a left child
      * the root of the 树. It is typically applied when the 节点 is a left child
     * of its parent
      * 翻译：of its parent
     * and needs to be rotated to the right.
      * 翻译：and needs to be rotated to the right.
     * </p>
     *
     * @param x The node to perform the zig operation on.
     * @return The new root node after the operation.
     */
    private Node rotateRight(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    /**
     * Zag operation.
      * 翻译：Zag operation.
     *
     * <p>
     * The zag operation is used to perform a single rotation on a node to move it
      * The zag operation is used to perform a single rotation on a 节点 to move it
     * closer to
      * 翻译：closer to
     * the root of the tree. It is typically applied when the node is a right child
      * the root of the 树. It is typically applied when the 节点 is a right child
     * of its parent
      * 翻译：of its parent
     * and needs to be rotated to the left.
      * 翻译：and needs to be rotated to the left.
     * </p>
     *
     * @param x The node to perform the zag operation on.
     * @return The new root node after the operation.
     */
    private Node rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    /**
     * Splay operation.
      * 翻译：Splay operation.
     *
     * <p>
     * The splay operation is the core operation of a splay tree. It moves a
      * The splay operation is the core operation of a splay 树. It moves a
     * specified node
      * specified 节点
     * closer to the root of the tree by performing a series of rotations. The goal
      * closer to the root of the 树 by performing a series of rotations. The goal
     * of the splay
      * 翻译：of the splay
     * operation is to improve the access time for frequently accessed nodes by
      * operation is to improve the access time for frequently accessed 节点s by
     * bringing them
      * 翻译：bringing them
     * closer to the root.
      * 翻译：closer to the root.
     * </p>
     *
     * <p>
     * The splay operation consists of three main cases:
      * 翻译：The splay operation consists of three main cases:
     * <ul>
     * <li>Zig-Zig case: Perform two consecutive rotations.</li>
     * <li>Zig-Zag case: Perform two consecutive rotations in opposite
     * directions.</li>
     * <li>Zag-Zag case: Perform two consecutive rotations.</li>
     * </ul>
     * </p>
     *
     * <p>
     * After performing the splay operation, the accessed node becomes the new root
      * After performing the splay operation, the accessed 节点 becomes the new root
     * of the tree.
      * of the 树.
     * </p>
     *
     * @param root The root of the subtree to splay.
     * @param key  The key to splay around.
     * @return The new root of the splayed subtree.
     */
    private Node splay(Node root, final int key) {
        if (root == null || root.key == key) {
            return root;
        }

        if (root.key > key) {
            if (root.left == null) {
                return root;
            }
            // Zig-Zig case
            if (root.left.key > key) {
                root.left.left = splay(root.left.left, key);
                root = rotateRight(root);
            } else if (root.left.key < key) {
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null) {
                    root.left = rotateLeft(root.left);
                }
            }
            return (root.left == null) ? root : rotateRight(root);
        } else {
            if (root.right == null) {
                return root;
            }
            // Zag-Zag case
            if (root.right.key > key) {
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null) {
                    root.right = rotateRight(root.right);
                }
            } else if (root.right.key < key) {
                root.right.right = splay(root.right.right, key);
                root = rotateLeft(root);
            }
            return (root.right == null) ? root : rotateLeft(root);
        }
    }

    private Node insertRec(Node root, final int key) {
        if (root == null) {
            return new Node(key);
        }

        if (key < root.key) {
            root.left = insertRec(root.left, key);
        } else if (key > root.key) {
            root.right = insertRec(root.right, key);
        } else {
            throw new DuplicateKeyException("Duplicate key: " + key);
        }

        return root;
    }

    public static class EmptyTreeException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public EmptyTreeException(String message) {
            super(message);
        }
    }

    public static class DuplicateKeyException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public DuplicateKeyException(String message) {
            super(message);
        }
    }

    private static class Node {
        final int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
            left = null;
            right = null;
        }
    }

    public interface TreeTraversal {
        /**
         * Recursive function for a specific order traversal.
          * Recursive 函数 for a specific order traversal.
         *
         * @param root   The root of the subtree to traverse.
         * @param result The list to store the traversal result.
         */
        void traverse(Node root, List<Integer> result);
    }

    private static final class InOrderTraversal implements TreeTraversal {
        private InOrderTraversal() {
        }

        public void traverse(Node root, List<Integer> result) {
            if (root != null) {
                traverse(root.left, result);
                result.add(root.key);
                traverse(root.right, result);
            }
        }
    }

    private static final class PreOrderTraversal implements TreeTraversal {
        private PreOrderTraversal() {
        }

        public void traverse(Node root, List<Integer> result) {
            if (root != null) {
                result.add(root.key);
                traverse(root.left, result);
                traverse(root.right, result);
            }
        }
    }

    private static final class PostOrderTraversal implements TreeTraversal {
        private PostOrderTraversal() {
        }

        public void traverse(Node root, List<Integer> result) {
            if (root != null) {
                traverse(root.left, result);
                traverse(root.right, result);
                result.add(root.key);
            }
        }
    }
}
