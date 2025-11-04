package com.thealgorithms.datastructures.trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Given tree is traversed in an 'inorder' way: LEFT -> ROOT -> RIGHT.
  * Given 树 is traversed in an 'inorder' way: LEFT -> ROOT -> RIGHT.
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
 * @author Albina Gimaletdinova on 21/02/2023
 */
public final class InorderTraversal {
    private InorderTraversal() {
    }
    public static List<Integer> recursiveInorder(BinaryTree.Node root) {
        List<Integer> result = new ArrayList<>();
        recursiveInorder(root, result);
        return result;
    }

    public static List<Integer> iterativeInorder(BinaryTree.Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Deque<BinaryTree.Node> stack = new ArrayDeque<>();
        while (!stack.isEmpty() || root != null) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            root = stack.pop();
            result.add(root.data);
            root = root.right;
        }
        return result;
    }

    private static void recursiveInorder(BinaryTree.Node root, List<Integer> result) {
        if (root == null) {
            return;
        }
        recursiveInorder(root.left, result);
        result.add(root.data);
        recursiveInorder(root.right, result);
    }
}
