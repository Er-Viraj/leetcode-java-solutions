// LeetCode 111 — Minimum Depth of Binary Tree (Easy)
// https://leetcode.com/problems/minimum-depth-of-binary-tree/
//
// Approach: breadth-first search, level by level, starting from the root.
// The first leaf we reach (a node with no children) is the nearest leaf,
// so its depth is the minimum depth. A node with only one child is NOT a
// leaf, so we must not stop there — BFS keeps going down the existing side.
// Time: O(n) — every node is visited at most once.
// Space: O(n) — the queue holds at most one level of the tree.

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int depth = 0;
        while (!queue.isEmpty()) {
            depth++;
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                if (node.left == null && node.right == null) {
                    return depth;
                }
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
        }
        return depth;
    }
}
