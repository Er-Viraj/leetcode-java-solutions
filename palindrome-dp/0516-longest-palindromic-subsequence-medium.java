// LeetCode 516. Longest Palindromic Subsequence (Medium)
// Approach: Interval DP in one rolling row. dp[j] holds the answer for
// s[i..j]; equal ends extend the inner interval by 2 (kept in prev), otherwise
// drop one end. Iterate i from the end so the row stays consistent.
// Time: O(n^2), Space: O(n)
class Solution {
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[] dp = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i] = 1;
            int prev = 0;
            for (int j = i + 1; j < n; j++) {
                int temp = dp[j];
                if (s.charAt(i) == s.charAt(j)) {
                    dp[j] = prev + 2;
                } else {
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                }
                prev = temp;
            }
        }
        return dp[n - 1];
    }
}
