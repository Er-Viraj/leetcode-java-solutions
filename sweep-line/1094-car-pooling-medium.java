// LeetCode 1094 — Car Pooling (Medium)
// https://leetcode.com/problems/car-pooling/
//
// Approach: Difference array over positions 0..1000. Each trip adds
// its passengers at the pickup point and removes them at the drop
// point, which models the half-open interval [from, to): passengers
// leaving at a point free their seats for passengers boarding there.
// Sweeping left to right gives the load on every segment; if it ever
// exceeds the capacity, the trips cannot all be served.
// Time: O(n + M), where M = 1001 positions.
// Space: O(M).

class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff = new int[1002];
        for (int[] trip : trips) {
            int passengers = trip[0];
            int from = trip[1];
            int to = trip[2];
            diff[from] += passengers;
            diff[to] -= passengers;
        }

        int load = 0;
        for (int change : diff) {
            load += change;
            if (load > capacity) {
                return false;
            }
        }
        return true;
    }
}
