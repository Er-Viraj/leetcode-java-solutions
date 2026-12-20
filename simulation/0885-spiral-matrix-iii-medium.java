// LeetCode 885 — Spiral Matrix III (Medium)
// https://leetcode.com/problems/spiral-matrix-iii/
//
// Approach: Simulate the spiral walk itself. Directions cycle east,
// south, west, north, and the leg length grows by one after every two
// legs (1, 1, 2, 2, 3, 3, ...). The walk is allowed to step outside the
// grid; only positions inside the rows x cols rectangle are recorded,
// in the order they are first visited, until all cells are collected.
// Time: O(max(rows, cols)^2) steps in the worst case, since the spiral
// may wander outside the grid before covering every cell.
// Space: O(1) extra, besides the returned array.

class Solution {
    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int[][] result = new int[rows * cols][2];
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        int row = rStart;
        int col = cStart;
        int found = 0;
        result[found++] = new int[]{row, col};
        int legLength = 1;
        int dir = 0;
        while (found < rows * cols) {
            for (int leg = 0; leg < 2 && found < rows * cols; leg++) {
                for (int step = 0; step < legLength && found < rows * cols; step++) {
                    row += dirs[dir][0];
                    col += dirs[dir][1];
                    if (row >= 0 && row < rows && col >= 0 && col < cols) {
                        result[found++] = new int[]{row, col};
                    }
                }
                dir = (dir + 1) % 4;
            }
            legLength++;
        }
        return result;
    }
}
