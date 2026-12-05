/**
 * LeetCode 54 - Spiral Matrix (Medium)
 * Day 23 - Matrix
 *
 * Problem: Given an m x n matrix, return all its elements in
 * clockwise spiral order, starting from the top-left corner and
 * peeling the outer layer inward.
 * Example: [[1,2,3],[4,5,6],[7,8,9]] -> [1,2,3,6,9,8,7,4,5].
 *
 * Approach: Keep four walls - top, bottom, left, right - and walk
 * them in order: top row left to right, right column top to bottom,
 * bottom row right to left, left column bottom to top. After each
 * edge, move that wall inward. The two guards before the bottom
 * and left edges matter: a single row or single column left over
 * must not be walked twice.
 *
 * Time: O(m * n), every cell is visited once
 *       | Space: O(1) besides the output list
 */
class Solution {
    public java.util.List<Integer> spiralOrder(int[][] matrix) {
        java.util.List<Integer> result = new java.util.ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++) {
                result.add(matrix[top][c]);
            }
            top++;

            for (int r = top; r <= bottom; r++) {
                result.add(matrix[r][right]);
            }
            right--;

            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    result.add(matrix[bottom][c]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    result.add(matrix[r][left]);
                }
                left++;
            }
        }
        return result;
    }
}
