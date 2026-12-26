// LeetCode 1143 — Longest Common Subsequence (Medium)
// https://leetcode.com/problems/longest-common-subsequence/
//
// Approach: 2D DP compressed to one rolling row. dp[j] is the LCS length
// for the processed prefix of text1 against text2[0..j). Matching
// characters extend the diagonal value (kept in prev), otherwise take
// the better of skipping a character from either string.
// Time: O(|text1| * |text2|).
// Space: O(|text2|).

class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text2.length();
        int[] dp = new int[n + 1];
        for (int i = 1; i <= text1.length(); i++) {
            int prev = 0;
            for (int j = 1; j <= n; j++) {
                int saved = dp[j];
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[j] = prev + 1;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prev = saved;
            }
        }
        return dp[n];
    }
}
