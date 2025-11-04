package com.thealgorithms.datastructures.trees;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * Given tree is traversed in a 'pre-order' way: ROOT -> LEFT -> RIGHT.
  * Given 树 is traversed in a 'pre-order' way: ROOT -> LEFT -> RIGHT.
 * Below are given the recursive and iterative implementations.
  * 翻译：Below are given the recursive and iterative implementations.
 *
 * Complexities:
  * 翻译：Complexities:
 * Recursive: O(n) - time, O(n) - space, where 'n' is the number of nodes in a tree.
  * Recursive: O(n) - time, O(n) - space, where 'n' is the number of 节点s in a 树.
 *
 * Iterative: O(n) - time, O(h) - space, where 'n' is the number of nodes in a tree
  * Iterative: O(n) - time, O(h) - space, where 'n' is the number of 节点s in a 树
 * and 'h' is the height of a binary tree.
  * and 'h' is the height of a binary 树.
 * In the worst case 'h' can be O(n) if tree is completely unbalanced, for instance:
  * In the worst case 'h' can be O(n) if 树 is completely unbalanced, for instance:
 * 5
  * 翻译：5
 *  \
  * 翻译：\
 *   6
  * 翻译：6
 *    \
  * 翻译：\
 *     7
  * 翻译：7
 *      \
  * 翻译：\
 *       8
  * 翻译：8
 *
 * @author Albina Gimaletdinova on 17/02/2023
 */
public final class PreOrderTraversal {
    private PreOrderTraversal() {
    }
    public static List<Integer> recursivePreOrder(BinaryTree.Node root) {
        List<Integer> result = new ArrayList<>();
        recursivePreOrder(root, result);
        return result;
    }

    public static List<Integer> iterativePreOrder(BinaryTree.Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Deque<BinaryTree.Node> stack = new LinkedList<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            BinaryTree.Node node = stack.pop();
            result.add(node.data);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }

        return result;
    }

    private static void recursivePreOrder(BinaryTree.Node root, List<Integer> result) {
        if (root == null) {
            return;
        }
        result.add(root.data);
        recursivePreOrder(root.left, result);
        recursivePreOrder(root.right, result);
    }
}
