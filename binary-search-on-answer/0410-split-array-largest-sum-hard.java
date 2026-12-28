// LeetCode 410 — Split Array Largest Sum (Hard)
// https://leetcode.com/problems/split-array-largest-sum/
//
// Approach: Binary search on the answer — the largest subarray
// sum. Feasibility is monotone: if a cap c lets the array be split
// into at most k non-empty parts each summing to at most c, every
// larger cap also does, so search for the smallest feasible cap in
// [max(nums), sum(nums)]. The check greedily extends the current
// part until the next element would exceed the cap, then starts a
// new part; greedy uses the fewest parts for a given cap.
// Time: O(n log S), where S is the sum of nums.
// Space: O(1).

class Solution {
    public int splitArray(int[] nums, int k) {
        int lo = 0;
        int hi = 0;
        for (int num : nums) {
            lo = Math.max(lo, num);
            hi += num;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canSplit(nums, k, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean canSplit(int[] nums, int k, int cap) {
        int parts = 1;
        int currentSum = 0;
        for (int num : nums) {
            if (currentSum + num > cap) {
                parts++;
                currentSum = 0;
                if (parts > k) {
                    return false;
                }
            }
            currentSum += num;
        }
        return true;
    }
}
