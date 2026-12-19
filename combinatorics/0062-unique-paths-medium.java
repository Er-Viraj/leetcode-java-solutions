// LeetCode 62 — Unique Paths (Medium)
// https://leetcode.com/problems/unique-paths/
//
// Approach: The number of ways to reach a cell is the sum of the ways to
// reach the cell above it and the cell to its left, since the robot only
// moves down or right. That is Pascal's rule again, so one rolling row is
// enough: dp[j] holds the ways for the current row, and dp[j] += dp[j - 1]
// folds in the left neighbour while the old dp[j] is the cell above. The
// first row is all ones (only rightward moves reach it).
// Time: O(m * n).
// Space: O(n) for the rolling row.

class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        for (int j = 0; j < n; j++) {
            dp[j] = 1;
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
}
