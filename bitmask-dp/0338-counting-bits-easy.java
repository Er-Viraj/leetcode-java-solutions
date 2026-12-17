// LeetCode 338 — Counting Bits (Easy)
// https://leetcode.com/problems/counting-bits/
//
// Approach: ans[i] reuses the answer for i with its lowest bit dropped.
// i >> 1 is i shifted right by one, so its set bits are exactly the set
// bits of i except possibly the last one. Adding back (i & 1) gives
// ans[i] = ans[i >> 1] + (i & 1). Since i >> 1 < i, that answer is
// already computed when filling the array left to right.
// Time: O(n).
// Space: O(1) extra, besides the output array.

class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ans[i] = ans[i >> 1] + (i & 1);
        }
        return ans;
    }
}
