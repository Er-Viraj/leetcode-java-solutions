// LeetCode 486 — Predict the Winner (Medium)
// https://leetcode.com/problems/predict-the-winner/
//
// Approach: interval DP on the score difference. Let dp[i][j] be the
// best (current player score - opponent score) achievable from the
// subarray nums[i..j]. Taking the left end gives nums[i] minus whatever
// difference the opponent then achieves on nums[i+1..j]; taking the
// right end is symmetric. The current player picks the larger option.
// A single element gives dp[i][i] = nums[i]. Player 1 wins (ties count)
// when dp[0][n-1] >= 0. Only the previous diagonal is needed, so a 1D
// array indexed by j, filled for i from n-1 down to 0, is enough:
// before updating dp[j] it holds dp[i+1][j], and dp[j-1] already holds
// dp[i][j-1] for the current i.
// Time: O(n^2).
// Space: O(n).

class Solution {
    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = nums[i];
            for (int j = i + 1; j < n; j++) {
                dp[j] = Math.max(nums[i] - dp[j], nums[j] - dp[j - 1]);
            }
        }
        return dp[n - 1] >= 0;
    }
}
