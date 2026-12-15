// LeetCode 787 — Cheapest Flights Within K Stops (Medium)
// https://leetcode.com/problems/cheapest-flights-within-k-stops/
//
// Approach: Bellman-Ford limited to k + 1 flights (k stops means at most
// k + 1 legs). Each round relaxes every flight once, extending routes by
// exactly one leg, so after r rounds dist holds the cheapest price using
// at most r flights. Reading from a copy of the previous round's prices
// is essential: relaxing in place would let one round chain several
// flights and silently break the stop limit. Plain Dijkstra does not
// work here because the cheapest route to a city may use too many stops.
// Time: O(k * E).
// Space: O(V).

import java.util.Arrays;

class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        final int INF = Integer.MAX_VALUE / 2;
        int[] dist = new int[n];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        for (int round = 0; round <= k; round++) {
            int[] next = dist.clone();
            for (int[] flight : flights) {
                int from = flight[0];
                int to = flight[1];
                int price = flight[2];
                if (dist[from] != INF && dist[from] + price < next[to]) {
                    next[to] = dist[from] + price;
                }
            }
            dist = next;
        }
        return dist[dst] == INF ? -1 : dist[dst];
    }
}
