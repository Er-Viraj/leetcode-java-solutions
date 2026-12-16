// LeetCode 416 — Partition Equal Subset Sum (Medium)
// https://leetcode.com/problems/partition-equal-subset-sum/
//
// Approach: 0/1 knapsack. If the total sum is odd, two equal halves
// are impossible. Otherwise the question is whether some subset sums
// to total / 2. dp[s] says whether sum s is reachable with the
// numbers seen so far; dp[0] is true (the empty subset). For each
// number, walk s downwards from the target so the same number is
// never used twice in one round, and set dp[s] if dp[s - num] holds.
// Time: O(n * target), where target is half the total sum.
// Space: O(target).

class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        if (total % 2 != 0) {
            return false;
        }
        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int s = target; s >= num; s--) {
                dp[s] = dp[s] || dp[s - num];
            }
            if (dp[target]) {
                return true;
            }
        }
        return dp[target];
    }
}
