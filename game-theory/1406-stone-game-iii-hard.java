// LeetCode 1406 — Stone Game III (Hard)
// https://leetcode.com/problems/stone-game-iii/
//
// Approach: suffix DP on the score difference. Let dp[i] be the best
// (current player score - opponent score) achievable from the suffix
// starting at i, where a move takes 1, 2 or 3 stones from the front.
// Taking k stones scores their sum minus dp[i + k], because the roles
// then swap; dp[n] = 0 (no stones left). Filling i from n-1 down to 0
// tries all three takes and keeps the maximum. A positive dp[0] means
// Alice (first player) wins, negative means Bob wins, zero is a tie.
// Stone values can be negative, so taking fewer stones is sometimes
// forced to be the least bad option — the max over k handles that.
// Time: O(n).
// Space: O(n).

class Solution {
    public String stoneGameIII(int[] stoneValue) {
        int n = stoneValue.length;
        int[] dp = new int[n + 3];
        for (int i = n - 1; i >= 0; i--) {
            int take = 0;
            dp[i] = Integer.MIN_VALUE;
            for (int k = 1; k <= 3 && i + k <= n; k++) {
                take += stoneValue[i + k - 1];
                dp[i] = Math.max(dp[i], take - dp[i + k]);
            }
        }
        if (dp[0] > 0) {
            return "Alice";
        }
        return dp[0] < 0 ? "Bob" : "Tie";
    }
}
