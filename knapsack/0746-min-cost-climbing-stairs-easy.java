// LeetCode 746 — Min Cost Climbing Stairs (Easy)
// https://leetcode.com/problems/min-cost-climbing-stairs/
//
// Approach: dp[i] is the cheapest total cost to reach step i, where
// reaching a step means paying its cost to leave it. You may start on
// step 0 or step 1, so dp[0] = cost[0] and dp[1] = cost[1]. Every
// later step is reached from one or two steps below, so
// dp[i] = cost[i] + min(dp[i - 1], dp[i - 2]). The top is one step
// past the last index, so the answer is min(dp[n - 1], dp[n - 2]).
// Only the last two values are needed, so keep them in two variables.
// Time: O(n).
// Space: O(1).

class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int twoBack = cost[0];
        int oneBack = cost[1];
        for (int i = 2; i < cost.length; i++) {
            int current = cost[i] + Math.min(oneBack, twoBack);
            twoBack = oneBack;
            oneBack = current;
        }
        return Math.min(oneBack, twoBack);
    }
}
