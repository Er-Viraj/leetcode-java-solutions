// LeetCode 377 — Combination Sum IV (Medium)
// https://leetcode.com/problems/combination-sum-iv/
//
// Approach: Despite the name this counts ordered sequences, so it is a
// counting DP over the total, not backtracking. dp[t] is the number of
// sequences summing to t; the last element of such a sequence can be any
// num, leaving a sequence summing to t - num, so dp[t] adds up dp[t - num]
// over every num that fits. dp[0] = 1 (the empty sequence). Iterating the
// total in the outer loop is what makes order matter.
// Time: O(target * nums.length).
// Space: O(target).

class Solution {
    public int combinationSum4(int[] nums, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int t = 1; t <= target; t++) {
            for (int num : nums) {
                if (num <= t) {
                    dp[t] += dp[t - num];
                }
            }
        }
        return dp[target];
    }
}
