// LeetCode 263 — Ugly Number (Easy)
// https://leetcode.com/problems/ugly-number/
//
// Approach: An ugly number is positive and has no prime factor other
// than 2, 3 or 5. Divide out every factor of 2, 3 and 5; what remains
// must be 1. Any leftover greater than 1 is another prime factor.
// Time: O(log n).
// Space: O(1).

class Solution {
    public boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }
        int[] factors = {2, 3, 5};
        for (int factor : factors) {
            while (n % factor == 0) {
                n /= factor;
            }
        }
        return n == 1;
    }
}
