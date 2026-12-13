// LeetCode 304 — Range Sum Query 2D - Immutable (Medium)
// https://leetcode.com/problems/range-sum-query-2d-immutable/
//
// Approach: 2D prefix sums. prefix[i + 1][j + 1] is the sum of the
// rectangle from (0, 0) to (i, j). A query rectangle is the big
// top-left rectangle minus the strip above it and the strip to its
// left, plus the corner that was subtracted twice (inclusion-exclusion).
// The extra zero row and column remove the border special cases.
// Time: O(m * n) to build, O(1) per query.
// Space: O(m * n) for the prefix matrix.

class NumMatrix {
    private final int[][] prefix;

    public NumMatrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        prefix = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                prefix[i + 1][j + 1] = matrix[i][j]
                        + prefix[i][j + 1]
                        + prefix[i + 1][j]
                        - prefix[i][j];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return prefix[row2 + 1][col2 + 1]
                - prefix[row1][col2 + 1]
                - prefix[row2 + 1][col1]
                + prefix[row1][col1];
    }
}
