/**
 * LeetCode 48 - Rotate Image (Medium)
 * Day 23 - Matrix
 *
 * Problem: Given an n x n matrix, rotate it 90 degrees clockwise
 * in place (no second matrix allowed).
 * Example: [[1,2,3],[4,5,6],[7,8,9]] -> [[7,4,1],[8,5,2],[9,6,3]].
 *
 * Approach: Two in-place steps. First transpose the matrix - swap
 * matrix[r][c] with matrix[c][r] for c > r only, so each pair is
 * swapped once. Then reverse every row. Transpose + row-reverse is
 * exactly a 90-degree clockwise rotation: the transpose maps
 * (r, c) to (c, r), and the reversal maps (c, r) to (c, n-1-r),
 * which is where a clockwise rotation sends (r, c).
 *
 * Time: O(n^2), every cell is touched a constant number of times
 *       | Space: O(1)
 */
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: transpose (swap only above the diagonal).
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                int temp = matrix[r][c];
                matrix[r][c] = matrix[c][r];
                matrix[c][r] = temp;
            }
        }

        // Step 2: reverse each row.
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n / 2; c++) {
                int temp = matrix[r][c];
                matrix[r][c] = matrix[r][n - 1 - c];
                matrix[r][n - 1 - c] = temp;
            }
        }
    }
}
