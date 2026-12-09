// LeetCode 113 — Path Sum II (Medium)
// https://leetcode.com/problems/path-sum-ii/
//
// Approach: depth-first search with backtracking. Walk one root-to-leaf
// path at a time, carrying the remaining sum and the nodes on the current
// path. At each node, add its value to the path and subtract it from the
// remaining sum. When we reach a leaf and the remaining sum is 0, we have
// found a valid path — save a copy of it. Then remove the node from the
// path (backtrack) before returning, so the next branch starts clean.
// Node values can be negative, so we cannot prune a branch just because
// the remaining sum goes below zero.
// Time: O(n) — every node is visited once; copying a path at a leaf costs
// O(h), so the total is O(n * h) in the worst case.
// Space: O(h) — the recursion stack plus the current path, where h is the
// height of the tree; the result list itself is not counted.

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, targetSum, new ArrayList<>(), result);
        return result;
    }

    private void dfs(TreeNode node, int remaining, List<Integer> path,
                     List<List<Integer>> result) {
        if (node == null) {
            return;
        }
        path.add(node.val);
        if (node.left == null && node.right == null && remaining == node.val) {
            result.add(new ArrayList<>(path));
        } else {
            dfs(node.left, remaining - node.val, path, result);
            dfs(node.right, remaining - node.val, path, result);
        }
        path.remove(path.size() - 1); // backtrack
    }
}
