// LeetCode 395 — Longest Substring with At Least K Repeating Characters (Medium)
// https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/
//
// Approach: divide and conquer on "bad" characters. Count the letters
// in the current range; any letter appearing fewer than k times can
// never belong to a valid substring inside this range, so split the
// range at the first such letter and solve both sides recursively. If
// every letter in the range appears at least k times, the whole range
// is valid. A range shorter than k cannot be valid.
// Time: O(n * alphabet) worst case — each split removes at least one
// distinct letter from further consideration, so depth is at most 26.
// Space: O(alphabet) recursion depth plus the 26-slot count array.

class Solution {
    public int longestSubstring(String s, int k) {
        return solve(s, 0, s.length(), k);
    }

    private int solve(String s, int start, int end, int k) {
        if (end - start < k) {
            return 0;
        }

        int[] count = new int[26];
        for (int i = start; i < end; i++) {
            count[s.charAt(i) - 'a']++;
        }

        for (int i = start; i < end; i++) {
            if (count[s.charAt(i) - 'a'] < k) {
                int left = solve(s, start, i, k);
                int right = solve(s, i + 1, end, k);
                return Math.max(left, right);
            }
        }
        return end - start;
    }
}
