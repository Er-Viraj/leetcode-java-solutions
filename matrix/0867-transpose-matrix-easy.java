/**
 * LeetCode 867 - Transpose Matrix (Easy)
 * Day 23 - Matrix
 *
 * Problem: Given a 2D integer array matrix, return its transpose -
 * the matrix flipped over its main diagonal, so the element at
 * (r, c) moves to (c, r). The input is m x n, the output is n x m.
 * Example: [[1,2,3],[4,5,6],[7,8,9]] -> [[1,4,7],[2,5,8],[3,6,9]].
 *
 * Approach: Allocate a fresh n x m result (a non-square matrix
 * cannot be transposed in place) and copy each cell to its
 * mirrored position: result[c][r] = matrix[r][c]. One pass over
 * every cell, nothing more.
 *
 * Time: O(m * n), every cell is visited once
 *       | Space: O(m * n) for the result matrix
 */
class Solution {
    public int[][] transpose(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[cols][rows];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                result[c][r] = matrix[r][c];
            }
        }
        return result;
    }
}
