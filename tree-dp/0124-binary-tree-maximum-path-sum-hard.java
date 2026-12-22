// LeetCode 124 — Binary Tree Maximum Path Sum (Hard)
// https://leetcode.com/problems/binary-tree-maximum-path-sum/
//
// Approach: Post-order DFS. Each call returns the best downward path sum
// starting at that node and going into at most one child. A child whose
// downward sum is negative is dropped (clamped to 0) because taking it
// would only hurt. The best path that bends at a node is
// node.val + clampedLeft + clampedRight; track the maximum over all nodes.
// The answer starts at Integer.MIN_VALUE so an all-negative tree still
// returns its least negative node.
// Time: O(n), every node visited once.
// Space: O(h) recursion stack, h = tree height.

class Solution {
    private int best;

    public int maxPathSum(TreeNode root) {
        best = Integer.MIN_VALUE;
        down(root);
        return best;
    }

    private int down(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = Math.max(0, down(node.left));
        int right = Math.max(0, down(node.right));
        best = Math.max(best, node.val + left + right);
        return node.val + Math.max(left, right);
    }
}
