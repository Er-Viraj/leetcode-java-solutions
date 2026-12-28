// LeetCode 1011 — Capacity To Ship Packages Within D Days (Medium)
// https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
//
// Approach: Binary search on the ship capacity. Feasibility is
// monotone: if capacity c ships everything within days, every
// larger capacity also does, so search for the smallest feasible
// capacity in [max(weights), sum(weights)] — below the heaviest
// package nothing can move, and the total sum ships in one day.
// The check greedily fills each day in order until the next
// package would overflow, then starts a new day.
// Time: O(n log S), where S is the sum of weights.
// Space: O(1).

class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int lo = 0;
        int hi = 0;
        for (int weight : weights) {
            lo = Math.max(lo, weight);
            hi += weight;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canShip(weights, days, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean canShip(int[] weights, int days, int capacity) {
        int daysUsed = 1;
        int load = 0;
        for (int weight : weights) {
            if (load + weight > capacity) {
                daysUsed++;
                load = 0;
                if (daysUsed > days) {
                    return false;
                }
            }
            load += weight;
        }
        return true;
    }
}
