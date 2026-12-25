// LeetCode 236 — Lowest Common Ancestor of a Binary Tree (Medium)
// https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/
//
// Approach: Post-order DFS. A node returns itself if it is p or q, and
// propagates a non-null result up from its subtrees. If both subtrees
// return non-null, p and q lie on opposite sides, so this node is the
// LCA. If only one side returns non-null, that result is passed up.
// Time: O(n).
// Space: O(h), h = height of the tree (recursion stack).

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
