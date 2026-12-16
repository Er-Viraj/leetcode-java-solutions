// LeetCode 494 — Target Sum (Medium)
// https://leetcode.com/problems/target-sum/
//
// Approach: split the numbers into a positive group P and a negative
// group N. Then sum(P) - sum(N) = target and sum(P) + sum(N) = total,
// so sum(P) = (total + target) / 2. Counting sign assignments is now
// counting subsets with that sum: a 0/1 knapsack where dp[s] is the
// number of ways to reach sum s. Walk s downwards for each number so
// it is used at most once; a zero correctly doubles every count,
// since it can take either sign. If total + target is odd or
// negative, no assignment can work.
// Time: O(n * subsetSum), where subsetSum is (total + target) / 2.
// Space: O(subsetSum).

class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        if (total + target < 0 || (total + target) % 2 != 0) {
            return 0;
        }
        int subsetSum = (total + target) / 2;
        int[] dp = new int[subsetSum + 1];
        dp[0] = 1;
        for (int num : nums) {
            for (int s = subsetSum; s >= num; s--) {
                dp[s] += dp[s - num];
            }
        }
        return dp[subsetSum];
    }
}
