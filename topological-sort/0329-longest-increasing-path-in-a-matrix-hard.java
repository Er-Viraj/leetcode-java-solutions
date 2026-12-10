// LeetCode 329 — Longest Increasing Path in a Matrix (Hard)
// https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
//
// Approach: DFS with memoisation. For a cell, the longest increasing
// path starting there is 1 plus the best answer among its neighbours
// with a strictly larger value. Because every step must go to a larger
// value, a path can never revisit a cell — the moves form a directed
// acyclic graph, so no visited set is needed and the recursion always
// terminates. Memoise each cell's answer in a table (0 means "not
// computed yet", every real path length is at least 1), so each cell is
// solved once and the final answer is the max over all cells. This is
// the same idea as a topological sort on the implicit DAG, written
// top-down.
// Time: O(m * n) — each cell computed once, at most 4 neighbours checked.
// Space: O(m * n) — the memo table, plus the recursion stack (at most m * n deep).

class Solution {

    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] memo = new int[m][n];
        int best = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                best = Math.max(best, dfs(matrix, r, c, memo));
            }
        }
        return best;
    }

    private int dfs(int[][] matrix, int r, int c, int[][] memo) {
        if (memo[r][c] != 0) {
            return memo[r][c]; // already computed
        }
        int best = 1; // the path containing only this cell
        for (int[] d : DIRS) {
            int nr = r + d[0], nc = c + d[1];
            if (nr < 0 || nr >= matrix.length || nc < 0 || nc >= matrix[0].length) {
                continue;
            }
            if (matrix[nr][nc] > matrix[r][c]) {
                best = Math.max(best, 1 + dfs(matrix, nr, nc, memo));
            }
        }
        memo[r][c] = best;
        return best;
    }
}
