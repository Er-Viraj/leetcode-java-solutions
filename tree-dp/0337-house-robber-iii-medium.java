// LeetCode 337 — House Robber III (Medium)
// https://leetcode.com/problems/house-robber-iii/
//
// Approach: Tree DP with two states per node, returned as a pair
// {robThis, skipThis}. Robbing a node forbids robbing its children, so
// robThis = node.val + skipLeft + skipRight. Skipping it leaves each child
// free to choose its better state: skipThis = max(left) + max(right).
// The answer is the better of the root's two states.
// Time: O(n), every node visited once.
// Space: O(h) recursion stack, h = tree height.

class Solution {
    public int rob(TreeNode root) {
        int[] states = dfs(root);
        return Math.max(states[0], states[1]);
    }

    // Returns {best if this node is robbed, best if this node is skipped}.
    private int[] dfs(TreeNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);
        int robThis = node.val + left[1] + right[1];
        int skipThis = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        return new int[] {robThis, skipThis};
    }
}
