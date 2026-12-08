// LeetCode 417 — Pacific Atlantic Water Flow (Medium)
// https://leetcode.com/problems/pacific-atlantic-water-flow/
//
// Approach: reverse the flow. Instead of checking from every cell whether
// water can run downhill to both oceans (far too slow), run BFS uphill from
// each ocean's border instead. Water flows downhill to an equal or lower
// cell, so reversed, a cell can be reached from the ocean if its neighbour
// is equal or HIGHER. Two BFS runs — one from the Pacific border (top row
// + left column), one from the Atlantic border (bottom row + right column)
// — mark every cell each ocean can reach; cells reached by both are the
// answer.
// Time: O(m * n) — each cell is visited at most twice.
// Space: O(m * n) — the two visited sets and the queues.

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];
        Queue<int[]> pacificQueue = new LinkedList<>();
        Queue<int[]> atlanticQueue = new LinkedList<>();
        for (int r = 0; r < m; r++) {
            pacificQueue.offer(new int[]{r, 0});
            pacific[r][0] = true;
            atlanticQueue.offer(new int[]{r, n - 1});
            atlantic[r][n - 1] = true;
        }
        for (int c = 0; c < n; c++) {
            pacificQueue.offer(new int[]{0, c});
            pacific[0][c] = true;
            atlanticQueue.offer(new int[]{m - 1, c});
            atlantic[m - 1][c] = true;
        }
        bfs(heights, pacific, pacificQueue);
        bfs(heights, atlantic, atlanticQueue);
        List<List<Integer>> result = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (pacific[r][c] && atlantic[r][c]) {
                    result.add(List.of(r, c));
                }
            }
        }
        return result;
    }

    private void bfs(int[][] heights, boolean[][] visited, Queue<int[]> queue) {
        int m = heights.length;
        int n = heights[0].length;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];
            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }
                if (visited[nr][nc]) {
                    continue;
                }
                if (heights[nr][nc] < heights[r][c]) {
                    continue;
                }
                visited[nr][nc] = true;
                queue.offer(new int[]{nr, nc});
            }
        }
    }
}
