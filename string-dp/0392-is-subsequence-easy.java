// LeetCode 392 — Is Subsequence (Easy)
// https://leetcode.com/problems/is-subsequence/
//
// Approach: Two pointers. Walk through t once, advancing the pointer in
// s whenever the current characters match. If every character of s was
// matched in order, s is a subsequence of t.
// Time: O(|t|).
// Space: O(1).

class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0;
        for (int j = 0; j < t.length() && i < s.length(); j++) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
        }
        return i == s.length();
    }
}
