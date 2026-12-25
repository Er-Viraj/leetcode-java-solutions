// LeetCode 235 — Lowest Common Ancestor of a Binary Search Tree (Easy)
// https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
//
// Approach: Use the BST ordering. If both p and q are smaller than the
// current node, their LCA lies in the left subtree; if both are larger,
// it lies in the right subtree. The first node where they split (or
// where one of them equals the current node) is the LCA.
// Time: O(h), h = height of the tree.
// Space: O(1).

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode cur = root;
        while (cur != null) {
            if (p.val < cur.val && q.val < cur.val) {
                cur = cur.left;
            } else if (p.val > cur.val && q.val > cur.val) {
                cur = cur.right;
            } else {
                return cur;
            }
        }
        return null;
    }
}
