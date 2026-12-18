// LeetCode 28 — Find the Index of the First Occurrence in a String (Easy)
// https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
//
// Approach: Knuth-Morris-Pratt. lps[i] is the length of the longest proper
// prefix of needle[0..i] that is also a suffix of it. While scanning the
// haystack, a mismatch after j matched characters does not restart the
// search: those j characters already end with a prefix of the needle of
// length lps[j - 1], so j falls back to that and scanning continues.
// The haystack index never moves backwards.
// Time: O(n + m), where n is the haystack length and m the needle length.
// Space: O(m) for the lps table.

class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (m == 0) {
            return 0;
        }
        int[] lps = new int[m];
        for (int i = 1, len = 0; i < m; ) {
            if (needle.charAt(i) == needle.charAt(len)) {
                lps[i++] = ++len;
            } else if (len > 0) {
                len = lps[len - 1];
            } else {
                lps[i++] = 0;
            }
        }
        for (int i = 0, j = 0; i < n; ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    return i - m;
                }
            } else if (j > 0) {
                j = lps[j - 1];
            } else {
                i++;
            }
        }
        return -1;
    }
}
