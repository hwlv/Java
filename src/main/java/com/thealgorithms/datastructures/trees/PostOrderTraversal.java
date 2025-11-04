package com.thealgorithms.datastructures.trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * Given tree is traversed in a 'post-order' way: LEFT -> RIGHT -> ROOT.
  * Given 树 is traversed in a 'post-order' way: LEFT -> RIGHT -> ROOT.
 * Below are given the recursive and iterative implementations.
  * 翻译：Below are given the recursive and iterative implementations.
 * <p>
 * Complexities:
  * 翻译：Complexities:
 * Recursive: O(n) - time, O(n) - space, where 'n' is the number of nodes in a tree.
  * Recursive: O(n) - time, O(n) - space, where 'n' is the number of 节点s in a 树.
 * <p>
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
public final class PostOrderTraversal {
    private PostOrderTraversal() {
    }
    public static List<Integer> recursivePostOrder(BinaryTree.Node root) {
        List<Integer> result = new ArrayList<>();
        recursivePostOrder(root, result);
        return result;
    }

    public static List<Integer> iterativePostOrder(BinaryTree.Node root) {
        LinkedList<Integer> result = new LinkedList<>();
        if (root == null) {
            return result;
        }

        Deque<BinaryTree.Node> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            BinaryTree.Node node = stack.pop();
            result.addFirst(node.data);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }

        return result;
    }

    private static void recursivePostOrder(BinaryTree.Node root, List<Integer> result) {
        if (root == null) {
            return;
        }
        recursivePostOrder(root.left, result);
        recursivePostOrder(root.right, result);
        result.add(root.data);
    }
}
