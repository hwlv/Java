package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * BoundaryTraversal
  * 翻译：BoundaryTraversal
 * <p>
 * Start with the Root:
  * 翻译：Start with the Root:
 * Add the root node to the boundary list.
  * Add the root 节点 to the boundary 列表.
 * Traverse the Left Boundary (Excluding Leaf Nodes):
  * 翻译：Traverse the Left Boundary (Excluding Leaf Nodes):
 * Move down the left side of the tree, adding each non-leaf node to the boundary list.
  * Move down the left side of the 树, adding each non-leaf 节点 to the boundary 列表.
 * If a node has a left child, go left; otherwise, go right.
  * If a 节点 has a left child, go left; otherwise, go right.
 * Visit All Leaf Nodes:
  * 翻译：Visit All Leaf Nodes:
 * Traverse the tree and add all leaf nodes to the boundary list, from left to right.
  * Traverse the 树 and add all leaf 节点s to the boundary 列表, from left to right.
 * Traverse the Right Boundary (Excluding Leaf Nodes) in Reverse Order:
  * 翻译：Traverse the Right Boundary (Excluding Leaf Nodes) in Reverse Order:
 * Move up the right side of the tree, adding each non-leaf node to a temporary list.
  * Move up the right side of the 树, adding each non-leaf 节点 to a temporary 列表.
 * If a node has a right child, go right; otherwise, go left.
  * If a 节点 has a right child, go right; otherwise, go left.
 * Reverse the temporary list and add it to the boundary list.
  * Reverse the temporary 列表 and add it to the boundary 列表.
 * Combine and Output:
  * 翻译：Combine and Output:
 * The final boundary list contains the root, left boundary, leaf nodes, and reversed right boundary in that order.
  * The final boundary 列表 contains the root, left boundary, leaf 节点s, and reversed right boundary in that order.
 */
public final class BoundaryTraversal {
    private BoundaryTraversal() {
    }

    // Main function for boundary traversal, returns a list of boundary nodes in order
    public static List<Integer> boundaryTraversal(BinaryTree.Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        // Add root node if it's not a leaf node
        if (!isLeaf(root)) {
            result.add(root.data);
        }

        // Add left boundary
        addLeftBoundary(root, result);

        // Add leaf nodes
        addLeaves(root, result);

        // Add right boundary
        addRightBoundary(root, result);

        return result;
    }

    // Adds the left boundary, including nodes that have no left child but have a right child
    private static void addLeftBoundary(BinaryTree.Node node, List<Integer> result) {
        BinaryTree.Node cur = node.left;

        // If there is no left child but there is a right child, treat the right child as part of the left boundary
        if (cur == null && node.right != null) {
            cur = node.right;
        }

        while (cur != null) {
            if (!isLeaf(cur)) {
                result.add(cur.data); // Add non-leaf nodes to result // Add non-leaf 节点s to result
            }
            if (cur.left != null) {
                cur = cur.left; // Move to the left child // 翻译：Move to the left child
            } else if (cur.right != null) {
                cur = cur.right; // If left child is null, move to the right child // 翻译：If left child is null, move to the right child
            } else {
                break; // Stop if there are no children // 翻译：Stop if there are no children
            }
        }
    }

    // Adds leaf nodes (nodes without children)
    private static void addLeaves(BinaryTree.Node node, List<Integer> result) {
        if (node == null) {
            return;
        }
        if (isLeaf(node)) {
            result.add(node.data); // Add leaf node // Add leaf 节点
        } else {
            addLeaves(node.left, result); // Recur for left subtree // Recur for left sub树
            addLeaves(node.right, result); // Recur for right subtree // Recur for right sub树
        }
    }

    // Adds the right boundary, excluding leaf nodes
    private static void addRightBoundary(BinaryTree.Node node, List<Integer> result) {
        BinaryTree.Node cur = node.right;
        List<Integer> temp = new ArrayList<>();

        // If no right boundary is present and there is no left subtree, skip
        if (cur != null && node.left == null) {
            return;
        }
        while (cur != null) {
            if (!isLeaf(cur)) {
                temp.add(cur.data); // Store non-leaf nodes temporarily // Store non-leaf 节点s temporarily
            }
            if (cur.right != null) {
                cur = cur.right; // Move to the right child // 翻译：Move to the right child
            } else if (cur.left != null) {
                cur = cur.left; // If right child is null, move to the left child // 翻译：If right child is null, move to the left child
            } else {
                break; // Stop if there are no children // 翻译：Stop if there are no children
            }
        }

        // Add the right boundary nodes in reverse order
        for (int i = temp.size() - 1; i >= 0; i--) {
            result.add(temp.get(i));
        }
    }

    // Checks if a node is a leaf node
    private static boolean isLeaf(BinaryTree.Node node) {
        return node.left == null && node.right == null;
    }

    // Iterative boundary traversal
    public static List<Integer> iterativeBoundaryTraversal(BinaryTree.Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        // Add root node if it's not a leaf node
        if (!isLeaf(root)) {
            result.add(root.data);
        }

        // Handle the left boundary
        BinaryTree.Node cur = root.left;
        if (cur == null && root.right != null) {
            cur = root.right;
        }
        while (cur != null) {
            if (!isLeaf(cur)) {
                result.add(cur.data); // Add non-leaf nodes to result // Add non-leaf 节点s to result
            }
            cur = (cur.left != null) ? cur.left : cur.right; // Prioritize left child, move to right if left is null // 翻译：Prioritize left child, move to right if left is null
        }

        // Add leaf nodes
        addLeaves(root, result);

        // Handle the right boundary using a stack (reverse order)
        cur = root.right;
        Deque<Integer> stack = new LinkedList<>();
        if (cur != null && root.left == null) {
            return result;
        }
        while (cur != null) {
            if (!isLeaf(cur)) {
                stack.push(cur.data); // Temporarily store right boundary nodes in a stack // Temporarily store right boundary 节点s in a 栈
            }
            cur = (cur.right != null) ? cur.right : cur.left; // Prioritize right child, move to left if right is null // 翻译：Prioritize right child, move to left if right is null
        }

        // Add the right boundary nodes from the stack to maintain the correct order
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        return result;
    }
}
