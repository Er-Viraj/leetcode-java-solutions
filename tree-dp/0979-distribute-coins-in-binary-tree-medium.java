// LeetCode 979 — Distribute Coins in Binary Tree (Medium)
// https://leetcode.com/problems/distribute-coins-in-binary-tree/
//
// Approach: Post-order DFS returning the excess coins of a subtree: coins
// the subtree holds minus the nodes it has (node.val - 1 + left + right).
// A positive excess must flow up to the parent, a negative one means coins
// must flow down; either way the edge to the parent carries abs(excess)
// coins, and each coin crossing an edge is one move. Summing abs(excess)
// over every node gives the total moves.
// Time: O(n), every node visited once.
// Space: O(h) recursion stack, h = tree height.

class Solution {
    private int moves;

    public int distributeCoins(TreeNode root) {
        moves = 0;
        excess(root);
        return moves;
    }

    private int excess(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = excess(node.left);
        int right = excess(node.right);
        moves += Math.abs(left) + Math.abs(right);
        return node.val - 1 + left + right;
    }
}
