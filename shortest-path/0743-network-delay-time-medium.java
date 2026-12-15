// LeetCode 743 — Network Delay Time (Medium)
// https://leetcode.com/problems/network-delay-time/
//
// Approach: Dijkstra from the source k over the directed weighted graph.
// The signal reaches a node at its shortest-path distance, so the time
// until every node has received it is the largest of those distances;
// if any node stays unreachable, the answer is -1. A min-heap always
// settles the closest unsettled node next, and stale heap entries
// (worse than the recorded distance) are skipped.
// Time: O(E log V).
// Space: O(V + E).

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            graph.get(edge[0]).add(new int[] {edge[1], edge[2]});
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        // Heap entries are {distance, node}.
        PriorityQueue<int[]> heap =
                new PriorityQueue<>((x, y) -> Integer.compare(x[0], y[0]));
        heap.offer(new int[] {0, k});

        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int d = cur[0];
            int node = cur[1];
            if (d > dist[node]) {
                continue; // stale entry, a shorter path already settled it
            }
            for (int[] next : graph.get(node)) {
                int nd = d + next[1];
                if (nd < dist[next[0]]) {
                    dist[next[0]] = nd;
                    heap.offer(new int[] {nd, next[0]});
                }
            }
        }

        int answer = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            answer = Math.max(answer, dist[i]);
        }
        return answer;
    }
}
