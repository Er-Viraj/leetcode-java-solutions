// LeetCode 829 — Consecutive Numbers Sum (Hard)
// https://leetcode.com/problems/consecutive-numbers-sum/
//
// Approach: Enumerate the length k of the consecutive run. A run of
// k positive integers starting at a sums to k*a + k*(k-1)/2, so it
// equals n exactly when n - k*(k-1)/2 is a positive multiple of k
// (then a is that quotient). The triangular part k*(k-1)/2 must stay
// below n, which bounds k by about sqrt(2n). k = 1 is the trivial
// run [n] itself and is counted, as the problem allows.
// Time: O(sqrt(n)).
// Space: O(1).

class Solution {
    public int consecutiveNumbersSum(int n) {
        int ways = 0;
        for (long k = 1; k * (k - 1) / 2 < n; k++) {
            long remaining = n - k * (k - 1) / 2;
            if (remaining % k == 0) {
                ways++;
            }
        }
        return ways;
    }
}
