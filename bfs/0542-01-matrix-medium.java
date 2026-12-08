// LeetCode 542 — 01 Matrix (Medium)
// https://leetcode.com/problems/01-matrix/
//
// Approach: multi-source BFS. Running BFS from every 1 would be far too
// slow, so flip the question: put ALL the 0s in the queue at once (distance
// 0) and let the wave spread outward. The first wave to reach a cell is the
// shortest distance to a 0, because BFS visits cells in increasing distance
// order. Unvisited cells start at -1, which doubles as the visited marker.
// Time: O(m * n) — every cell is enqueued and processed once.
// Space: O(m * n) — the queue and the answer matrix.

import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[][] dist = new int[m][n];
        Queue<int[]> queue = new LinkedList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 0) {
                    queue.offer(new int[]{r, c});
                    dist[r][c] = 0;
                } else {
                    dist[r][c] = -1;
                }
            }
        }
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
                if (dist[nr][nc] != -1) {
                    continue;
                }
                dist[nr][nc] = dist[r][c] + 1;
                queue.offer(new int[]{nr, nc});
            }
        }
        return dist;
    }
}
