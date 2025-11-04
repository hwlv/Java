package com.thealgorithms.datastructures.trees;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Given 2 binary trees.
  * Given 2 binary 树s.
 * This code checks whether they are the same (structurally identical and have the same values) or
  * 翻译：This code checks whether they are the same (structurally identical and have the same values) or
 * not. <p> Example:
  * 翻译：not. <p> Example:
 * 1. Binary trees:
  * 1. Binary 树s:
 *      1                 1
  * 翻译：1                 1
 *     / \               / \
  * 翻译：/ \               / \
 *    2   3             2   3
  * 翻译：2   3             2   3
 *   /\   /\           /\   /\
  * 翻译：/\   /\           /\   /\
 *  4  5 6  7         4  5 6  7
  * 翻译：4  5 6  7         4  5 6  7
 * These trees are the same, so the code returns 'true'.
  * These 树s are the same, so the code 返回s 'true'.
 * <p>
 * 2. Binary trees:
  * 2. Binary 树s:
 *      1   1
  * 翻译：1   1
 *     /     \
  * 翻译：/     \
 *    2       2
  * 翻译：2       2
 * These trees are NOT the same (the structure differs), so the code returns 'false'.
  * These 树s are NOT the same (the structure differs), so the code 返回s 'false'.
 * <p>
 * This solution implements the breadth-first search (BFS) algorithm.
  * This solution implements the breadth-first search (BFS) 算法.
 * For each tree we create a queue and iterate the trees using these queues.
  * For each 树 we create a 队列 and iterate the 树s using these 队列s.
 * On each step we check the nodes for equality, and if the nodes are not the same, return false.
  * On each step we check the 节点s for equality, and if the 节点s are not the same, 返回 false.
 * Otherwise, add children nodes to the queues and continue traversing the trees.
  * Otherwise, add children 节点s to the 队列s and continue traversing the 树s.
 * <p>
 * Complexities:
  * 翻译：Complexities:
 * O(N) - time, where N is the number of nodes in a binary tree,
  * O(N) - time, where N is the number of 节点s in a binary 树,
 * O(N) - space, where N is the number of nodes in a binary tree.
  * O(N) - space, where N is the number of 节点s in a binary 树.
 *
 * @author Albina Gimaletdinova on 13/01/2023
 */
public final class SameTreesCheck {
    private SameTreesCheck() {
    }
    public static boolean check(BinaryTree.Node p, BinaryTree.Node q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }

        Deque<BinaryTree.Node> q1 = new ArrayDeque<>();
        Deque<BinaryTree.Node> q2 = new ArrayDeque<>();
        q1.add(p);
        q2.add(q);
        while (!q1.isEmpty() && !q2.isEmpty()) {
            BinaryTree.Node first = q1.poll();
            BinaryTree.Node second = q2.poll();
            // check that some node can be null
            // if the check is true: both nodes are null or both nodes are not null
            if (!equalNodes(first, second)) {
                return false;
            }

            if (first != null) {
                if (!equalNodes(first.left, second.left)) {
                    return false;
                }
                if (first.left != null) {
                    q1.add(first.left);
                    q2.add(second.left);
                }

                if (!equalNodes(first.right, second.right)) {
                    return false;
                }
                if (first.right != null) {
                    q1.add(first.right);
                    q2.add(second.right);
                }
            }
        }
        return true;
    }

    private static boolean equalNodes(BinaryTree.Node p, BinaryTree.Node q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        return p.data == q.data;
    }
}
