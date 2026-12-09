// LeetCode 104 — Maximum Depth of Binary Tree (Easy)
// https://leetcode.com/problems/maximum-depth-of-binary-tree/
//
// Approach: depth-first search, bottom up. The depth of a tree is 1 (for
// the root itself) plus the depth of its deeper subtree. Each node asks its
// two children how deep they go, keeps the larger answer and adds 1. An
// empty tree has depth 0 — that is the base case.
// Time: O(n) — every node is visited exactly once.
// Space: O(h) — the recursion stack holds one frame per level of the
// current path, where h is the height of the tree (O(log n) balanced,
// O(n) for a completely skewed tree).

class Solution {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
