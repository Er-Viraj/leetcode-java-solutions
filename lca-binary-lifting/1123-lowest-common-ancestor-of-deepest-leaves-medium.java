// LeetCode 1123 — Lowest Common Ancestor of Deepest Leaves (Medium)
// https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/
//
// Approach: DFS returning, for each subtree, the depth of its deepest
// leaf and the LCA of those deepest leaves. If the left and right
// depths are equal, the current node joins both sides, so it is the
// LCA. Otherwise the deeper side's answer is passed up unchanged.
// Time: O(n).
// Space: O(h), h = height of the tree (recursion stack).

class Solution {
    private static class Result {
        TreeNode node;
        int depth;

        Result(TreeNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        return dfs(root).node;
    }

    private Result dfs(TreeNode node) {
        if (node == null) {
            return new Result(null, 0);
        }
        Result left = dfs(node.left);
        Result right = dfs(node.right);
        if (left.depth == right.depth) {
            return new Result(node, left.depth + 1);
        }
        if (left.depth > right.depth) {
            return new Result(left.node, left.depth + 1);
        }
        return new Result(right.node, right.depth + 1);
    }
}
