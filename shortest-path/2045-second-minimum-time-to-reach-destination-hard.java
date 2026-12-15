// LeetCode 2045 — Second Minimum Time to Reach Destination (Hard)
// https://leetcode.com/problems/second-minimum-time-to-reach-destination/
//
// Approach: Dijkstra variant that keeps the two smallest DISTINCT arrival
// times per vertex. A min-heap pops arrivals in increasing time order;
// an arrival is accepted only if it is strictly better than the stored
// second best and not equal to the best (equal times do not count as a
// second minimum). Each vertex is therefore expanded at most twice.
// Departure waits for green: signals are green on intervals where
// (t / change) is even and red where it is odd, so on red we wait until
// the next multiple of change before traversing the edge. The moment
// vertex n accepts its second distinct arrival, that time is the answer.
// Time: O(E log V).
// Space: O(V + E).

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int secondMinimum(int n, int[][] edges, int time, int change) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        // best[v][0] = smallest arrival, best[v][1] = second smallest distinct.
        int[][] best = new int[n + 1][2];
        for (int[] row : best) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Heap entries are {arrivalTime, vertex}.
        PriorityQueue<int[]> heap =
                new PriorityQueue<>((x, y) -> Integer.compare(x[0], y[0]));
        heap.offer(new int[] {0, 1});

        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int t = cur[0];
            int node = cur[1];

            if (t < best[node][0]) {
                best[node][1] = best[node][0];
                best[node][0] = t;
            } else if (t > best[node][0] && t < best[node][1]) {
                best[node][1] = t;
            } else {
                continue; // duplicate or no better than the second best
            }

            if (node == n && best[node][1] != Integer.MAX_VALUE) {
                return best[node][1];
            }

            int depart = t;
            if ((t / change) % 2 == 1) {
                depart = (t / change + 1) * change; // wait for green
            }
            int arrive = depart + time;
            for (int next : graph.get(node)) {
                if (arrive < best[next][1] && arrive != best[next][0]) {
                    heap.offer(new int[] {arrive, next});
                }
            }
        }
        return -1; // unreachable in a connected graph, kept for safety
    }
}
