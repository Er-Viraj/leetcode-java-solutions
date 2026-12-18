// LeetCode 214 — Shortest Palindrome (Hard)
// https://leetcode.com/problems/shortest-palindrome/
//
// Approach: only characters can be added at the front, so the part of s
// that stays untouched must already be a palindrome starting at index 0,
// and we want the longest such prefix. In the combined string
// s + '#' + reverse(s), the KMP prefix function at the last position gives
// the longest prefix of s that is also a suffix of reverse(s), which is
// exactly the longest palindromic prefix. The '#' separator stops the
// match from running past the whole of s. Prepend the reverse of the
// remaining suffix.
// Time: O(n).
// Space: O(n) for the combined string and the prefix table.

class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + rev;
        int[] lps = new int[combined.length()];
        for (int i = 1, len = 0; i < combined.length(); ) {
            if (combined.charAt(i) == combined.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        int keep = lps[combined.length() - 1];
        return rev.substring(0, s.length() - keep) + s;
    }
}
