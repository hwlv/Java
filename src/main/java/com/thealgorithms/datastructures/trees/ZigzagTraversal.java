package com.thealgorithms.datastructures.trees;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

/**
 * Given a binary tree.
  * Given a binary 树.
 * This code returns the zigzag level order traversal of its nodes' values.
  * This code 返回s the zigzag level order traversal of its 节点s' values.
 * Binary tree:
  * Binary 树:
 *                               7
  * 翻译：7
 *                   /                         \
  * 翻译：/                         \
 *                6                           3
  * 翻译：6                           3
 *         /                \             /             \
  * 翻译：/                \             /             \
 *      2                    4         10                19
  * 翻译：2                    4         10                19
 * Zigzag traversal:
  * 翻译：Zigzag traversal:
 * [[7], [3, 6], [2, 4, 10, 19]]
  * 翻译：[[7], [3, 6], [2, 4, 10, 19]]
 * <p>
 * This solution implements the breadth-first search (BFS) algorithm using a queue.
  * This solution implements the breadth-first search (BFS) 算法 using a 队列.
 * 1. The algorithm starts with a root node. This node is added to a queue.
  * 1. The 算法 starts with a root 节点. This 节点 is added to a 队列.
 * 2. While the queue is not empty:
  * 2. While the 队列 is not empty:
 *  - each time we enter the while-loop we get queue size. Queue size refers to the number of nodes
  * - each time we enter the while-loop we get 队列 size. Queue size refers to the number of 节点s
 * at the current level.
  * 翻译：at the current level.
 *  - we traverse all the level nodes in 2 ways: from left to right OR from right to left
  * - we traverse all the level 节点s in 2 ways: from left to right OR from right to left
 *    (this state is stored on `prevLevelFromLeftToRight` variable)
  * 翻译：(this state is stored on `prevLevelFromLeftToRight` variable)
 *  - if the current node has children we add them to a queue
  * - if the current 节点 has children we add them to a 队列
 *  - add level with nodes to a result.
  * - add level with 节点s to a result.
 * <p>
 * Complexities:
  * 翻译：Complexities:
 * O(N) - time, where N is the number of nodes in a binary tree
  * O(N) - time, where N is the number of 节点s in a binary 树
 * O(N) - space, where N is the number of nodes in a binary tree
  * O(N) - space, where N is the number of 节点s in a binary 树
 *
 * @author Albina Gimaletdinova on 11/01/2023
 */
public final class ZigzagTraversal {
    private ZigzagTraversal() {
    }
    public static List<List<Integer>> traverse(BinaryTree.Node root) {
        if (root == null) {
            return List.of();
        }

        List<List<Integer>> result = new ArrayList<>();

        // create a queue
        Deque<BinaryTree.Node> q = new ArrayDeque<>();
        q.offer(root);
        // start with writing nodes from left to right
        boolean prevLevelFromLeftToRight = false;

        while (!q.isEmpty()) {
            int nodesOnLevel = q.size();
            List<Integer> level = new LinkedList<>();
            // traverse all the level nodes
            for (int i = 0; i < nodesOnLevel; i++) {
                BinaryTree.Node node = q.poll();
                if (prevLevelFromLeftToRight) {
                    level.add(0, node.data);
                } else {
                    level.add(node.data);
                }
                if (node.left != null) {
                    q.offer(node.left);
                }
                if (node.right != null) {
                    q.offer(node.right);
                }
            }
            // the next level node traversal will be from the other side
            prevLevelFromLeftToRight = !prevLevelFromLeftToRight;
            result.add(level);
        }
        return result;
    }
}
