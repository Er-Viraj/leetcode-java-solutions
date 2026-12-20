// LeetCode 498 — Diagonal Traverse (Medium)
// https://leetcode.com/problems/diagonal-traverse/
//
// Approach: Walk the matrix cell by cell, always moving diagonally —
// up-right on even diagonals (row + col even) and down-left on odd ones.
// When the next step would leave the matrix, bounce to the start of the
// next diagonal: hitting the top or right edge on an up-right run shifts
// right (or down at the last column), and hitting the left or bottom
// edge on a down-left run shifts down (or right at the last row).
// Time: O(m * n) — every cell is visited once.
// Space: O(1) extra, besides the returned array.

class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] result = new int[m * n];
        int row = 0;
        int col = 0;
        for (int i = 0; i < result.length; i++) {
            result[i] = mat[row][col];
            if ((row + col) % 2 == 0) {
                // Moving up-right.
                if (col == n - 1) {
                    row++;
                } else if (row == 0) {
                    col++;
                } else {
                    row--;
                    col++;
                }
            } else {
                // Moving down-left.
                if (row == m - 1) {
                    col++;
                } else if (col == 0) {
                    row++;
                } else {
                    row++;
                    col--;
                }
            }
        }
        return result;
    }
}
