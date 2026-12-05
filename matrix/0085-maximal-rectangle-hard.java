/**
 * LeetCode 85 - Maximal Rectangle (Hard)
 * Day 23 - Matrix
 *
 * Problem: Given a binary matrix of '0's and '1's, return the area
 * of the largest rectangle containing only '1's.
 * Example: [["1","0","1","0","0"],["1","0","1","1","1"],
 *           ["1","1","1","1","1"],["1","0","0","1","0"]] -> 6.
 *
 * Approach: Reduce the 2D problem to a 1D histogram problem, one
 * histogram per row (the same idea as Day 22's Largest Rectangle
 * in Histogram, #84). heights[c] counts consecutive '1's above
 * and including the current cell in column c; a '0' resets it to
 * 0. After updating heights for a row, run the monotonic-stack
 * largest-rectangle pass on them and keep the best area seen.
 *
 * Time: O(m * n), each cell updates one height and is pushed and
 *       popped from the stack once
 *       | Space: O(n) for the heights array and the stack
 */
class Solution {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int maxArea = 0;

        for (char[] row : matrix) {
            for (int c = 0; c < cols; c++) {
                heights[c] = row[c] == '1' ? heights[c] + 1 : 0;
            }
            maxArea = Math.max(maxArea, largestRectangleArea(heights));
        }
        return maxArea;
    }

    private int largestRectangleArea(int[] heights) {
        java.util.Deque<Integer> stack = new java.util.ArrayDeque<>();
        int maxArea = 0;

        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];
            while (!stack.isEmpty() && heights[stack.peek()] > current) {
                int height = heights[stack.pop()];
                int left = stack.isEmpty() ? -1 : stack.peek();
                maxArea = Math.max(maxArea, height * (i - left - 1));
            }
            stack.push(i);
        }
        return maxArea;
    }
}
