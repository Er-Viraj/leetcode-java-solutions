// LeetCode 115 — Distinct Subsequences (Hard)
// https://leetcode.com/problems/distinct-subsequences/
//
// Approach: Counting DP over prefixes, compressed to one row updated
// right to left. dp[j] is the number of ways to form t[0..j) from the
// processed prefix of s; dp[0] = 1 because the empty target can always
// be formed. When s[i] equals t[j - 1], we may either use that character
// (adding dp[j - 1] ways) or skip it (keeping dp[j]).
// Time: O(|s| * |t|).
// Space: O(|t|).

class Solution {
    public int numDistinct(String s, String t) {
        int n = t.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 0; i < s.length(); i++) {
            for (int j = n; j >= 1; j--) {
                if (s.charAt(i) == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                }
            }
        }
        return dp[n];
    }
}
