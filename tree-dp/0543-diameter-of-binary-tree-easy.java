// LeetCode 543 — Diameter of Binary Tree (Easy)
// https://leetcode.com/problems/diameter-of-binary-tree/
//
// Approach: One post-order DFS. Each call returns the height of its subtree
// (in edges down to the deepest leaf). The longest path that bends at a node
// is leftHeight + rightHeight + 2 edges... measured via heights in nodes:
// with height(null) = 0 and height(leaf) = 1, the path through a node has
// leftHeight + rightHeight edges. Keep the maximum seen anywhere; the
// diameter need not pass through the root.
// Time: O(n), every node visited once.
// Space: O(h) recursion stack, h = tree height.

class Solution {
    private int best;

    public int diameterOfBinaryTree(TreeNode root) {
        best = 0;
        height(root);
        return best;
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        best = Math.max(best, left + right);
        return 1 + Math.max(left, right);
    }
}
