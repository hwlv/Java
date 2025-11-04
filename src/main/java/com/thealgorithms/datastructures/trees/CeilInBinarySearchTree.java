package com.thealgorithms.datastructures.trees;

import com.thealgorithms.datastructures.trees.BinaryTree.Node;

/**
 * Problem Statement Ceil value for any number x in a collection is a number y
  * 翻译：Problem Statement Ceil value for any number x in a collection is a number y
 * which is either equal to x or the least greater number than x.
  * 翻译：which is either equal to x or the least greater number than x.
 *
 * Problem: Given a binary search tree containing positive integer values. Find
  * Problem: Given a binary search 树 containing positive integer values. Find
 * ceil value for a given key in O(lg(n)) time. In case if it is not present
  * 翻译：ceil value for a given key in O(lg(n)) time. In case if it is not present
 * return -1.
  * 返回 -1.
 *
 * Ex.1. [30,20,40,10,25,35,50] represents level order traversal of a binary
  * 翻译：Ex.1. [30,20,40,10,25,35,50] represents level order traversal of a binary
 * search tree. Find ceil for 10. Answer: 20
  * search 树. Find ceil for 10. Answer: 20
 *
 * Ex.2. [30,20,40,10,25,35,50] represents level order traversal of a binary
  * 翻译：Ex.2. [30,20,40,10,25,35,50] represents level order traversal of a binary
 * search tree. Find ceil for 22 Answer: 25
  * search 树. Find ceil for 22 Answer: 25
 *
 * Ex.2. [30,20,40,10,25,35,50] represents level order traversal of a binary
  * 翻译：Ex.2. [30,20,40,10,25,35,50] represents level order traversal of a binary
 * search tree. Find ceil for 52 Answer: -1
  * search 树. Find ceil for 52 Answer: -1
 *
 * Solution 1: Brute Force Solution: Do an inorder traversal and save result
  * 翻译：Solution 1: Brute Force Solution: Do an inorder traversal and save result
 * into an array. Iterate over the array to get an element equal to or greater
  * into an 数组. Iterate over the 数组 to get an element equal to or greater
 * than current key. Time Complexity: O(n) Space Complexity: O(n) for auxillary
  * 翻译：than current key. Time Complexity: O(n) Space Complexity: O(n) for auxillary
 * array to save inorder representation of tree.
  * 数组 to save inorder representation of 树.
 * <p>
 * <p>
 * Solution 2: Brute Force Solution: Do an inorder traversal and save result
  * 翻译：Solution 2: Brute Force Solution: Do an inorder traversal and save result
 * into an array.Since array is sorted do a binary search over the array to get
  * into an 数组.Since 数组 is sorted do a binary search over the 数组 to get
 * an element equal to or greater than current key. Time Complexity: O(n) for
  * 翻译：an element equal to or greater than current key. Time Complexity: O(n) for
 * traversal of tree and O(lg(n)) for binary search in array. Total = O(n) Space
  * traversal of 树 and O(lg(n)) for binary search in 数组. Total = O(n) Space
 * Complexity: O(n) for auxillary array to save inorder representation of tree.
  * Complexity: O(n) for auxillary 数组 to save inorder representation of 树.
 * <p>
 * <p>
 * Solution 3: Optimal We can do a DFS search on given tree in following
  * Solution 3: Optimal We can do a DFS search on given 树 in following
 * fashion. i) if root is null then return null because then ceil doesn't exist
  * fashion. i) if root is null then 返回 null because then ceil doesn't exist
 * ii) If key is lesser than root value than ceil will be in right subtree so
  * ii) If key is lesser than root value than ceil will be in right sub树 so
 * call recursively on right subtree iii) if key is greater than current root,
  * call recursively on right sub树 iii) if key is greater than current root,
 * then either a) the root is ceil b) ceil is in left subtree: call for left
  * then either a) the root is ceil b) ceil is in left sub树: call for left
 * subtree. If left subtree returns a non-null value then that will be ceil
  * sub树. If left sub树 返回s a non-null value then that will be ceil
 * otherwise the root is ceil
  * 翻译：otherwise the root is ceil
 */
public final class CeilInBinarySearchTree {
    private CeilInBinarySearchTree() {
    }

    public static Node getCeil(Node root, int key) {
        if (root == null) {
            return null;
        }

        // if root value is same as key than root is the ceiling
        if (root.data == key) {
            return root;
        }

        // if root value is lesser than key then ceil must be in right subtree
        if (root.data < key) {
            return getCeil(root.right, key);
        }

        // if root value is greater than key then ceil can be in left subtree or if
        // it is not in left subtree then current node will be ceil
        Node result = getCeil(root.left, key);

        // if result is null it means that there is no ceil in children subtrees
        // and the root is the ceil otherwise the returned node is the ceil.
        return result == null ? root : result;
    }
}
