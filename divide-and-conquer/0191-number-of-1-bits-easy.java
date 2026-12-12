// LeetCode 191 — Number of 1 Bits (Easy)
// https://leetcode.com/problems/number-of-1-bits/
//
// Approach: parallel bit counting (divide and conquer on the bits).
// Adjacent 1-bit fields are summed into 2-bit fields, then 4-bit, 8-bit,
// 16-bit and finally one 32-bit field, using masks to keep the fields
// from bleeding into each other. Five fixed steps, no loop over bits.
// Time: O(1) — exactly five mask-and-add steps.
// Space: O(1).

class Solution {
    public int hammingWeight(int n) {
        n = n - ((n >>> 1) & 0x55555555);
        n = (n & 0x33333333) + ((n >>> 2) & 0x33333333);
        n = (n + (n >>> 4)) & 0x0f0f0f0f;
        n = n + (n >>> 8);
        n = n + (n >>> 16);
        return n & 0x3f;
    }
}
