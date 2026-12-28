// LeetCode 875 — Koko Eating Bananas (Medium)
// https://leetcode.com/problems/koko-eating-bananas/
//
// Approach: Binary search on the eating speed. Feasibility is
// monotone: if speed k finishes within h hours, every faster speed
// also does, so search for the smallest feasible k in
// [1, max(piles)]. The check sums ceil(pile / k) over all piles,
// computed as (pile + k - 1) / k with integer division, and stops
// early once the total passes h.
// Time: O(n log M), where M is the largest pile.
// Space: O(1).

class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1;
        int hi = 0;
        for (int pile : piles) {
            hi = Math.max(hi, pile);
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canFinish(piles, h, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean canFinish(int[] piles, int h, int speed) {
        long hours = 0;
        for (int pile : piles) {
            hours += (pile + speed - 1) / speed;
            if (hours > h) {
                return false;
            }
        }
        return true;
    }
}
