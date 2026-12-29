// LeetCode 264 — Ugly Number II (Medium)
// https://leetcode.com/problems/ugly-number-ii/
//
// Approach: Three-pointer DP merge. Every ugly number after 1 is an
// earlier ugly number times 2, 3 or 5, so keep one pointer per factor
// into the list built so far. The next ugly number is the smallest of
// the three candidates; advance every pointer whose candidate equals
// it, which also removes duplicates (e.g. 2*3 = 3*2). Candidates use
// long because multiplying a large ugly number can overflow int even
// though the nth ugly number itself fits in int.
// Time: O(n).
// Space: O(n).

class Solution {
    public int nthUglyNumber(int n) {
        int[] ugly = new int[n];
        ugly[0] = 1;
        int p2 = 0;
        int p3 = 0;
        int p5 = 0;
        for (int i = 1; i < n; i++) {
            long next2 = ugly[p2] * 2L;
            long next3 = ugly[p3] * 3L;
            long next5 = ugly[p5] * 5L;
            long next = Math.min(next2, Math.min(next3, next5));
            ugly[i] = (int) next;
            if (next == next2) {
                p2++;
            }
            if (next == next3) {
                p3++;
            }
            if (next == next5) {
                p5++;
            }
        }
        return ugly[n - 1];
    }
}
