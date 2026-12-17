// LeetCode 847 — Shortest Path Visiting All Nodes (Hard)
// https://leetcode.com/problems/shortest-path-visiting-all-nodes/
//
// Approach: BFS over states (node, visitedMask), where bit i of the
// mask means node i has been visited at least once. Every node is a
// possible start, so seed the queue with all n states (i, 1 << i) at
// distance 0 and expand level by level; moving along an edge sets the
// neighbour's bit. Because BFS explores in order of path length, the
// first state whose mask has every bit set gives the shortest walk
// that visits all nodes. A visited set over (node, mask) pairs keeps
// each state processed once (n <= 12, so at most 12 * 2^12 states).
// Time: O(n^2 * 2^n).
// Space: O(n * 2^n).

class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        if (n == 1) {
            return 0;
        }
        int fullMask = (1 << n) - 1;
        boolean[][] seen = new boolean[n][1 << n];
        java.util.Queue<int[]> queue = new java.util.ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            seen[i][1 << i] = true;
            queue.offer(new int[] {i, 1 << i});
        }
        int steps = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            steps++;
            for (int k = 0; k < size; k++) {
                int[] state = queue.poll();
                int node = state[0];
                int mask = state[1];
                for (int next : graph[node]) {
                    int nextMask = mask | (1 << next);
                    if (nextMask == fullMask) {
                        return steps;
                    }
                    if (!seen[next][nextMask]) {
                        seen[next][nextMask] = true;
                        queue.offer(new int[] {next, nextMask});
                    }
                }
            }
        }
        return -1;
    }
}
