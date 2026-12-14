// LeetCode 877 — Stone Game (Medium)
// https://leetcode.com/problems/stone-game/
//
// Approach: same score-difference interval DP as Predict the Winner.
// dp[j] (for the current left end i) is the best (current player score
// - opponent score) from piles[i..j]; taking an end scores that pile
// minus the difference the opponent achieves on what remains. Alice
// wins when the final difference is positive. (With an even number of
// piles and an odd total she can in fact always force a win by taking
// all even-indexed or all odd-indexed piles, but the DP proves it for
// the given input without relying on that parity argument.)
// Time: O(n^2).
// Space: O(n).

class Solution {
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        int[] dp = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = piles[i];
            for (int j = i + 1; j < n; j++) {
                dp[j] = Math.max(piles[i] - dp[j], piles[j] - dp[j - 1]);
            }
        }
        return dp[n - 1] > 0;
    }
}
