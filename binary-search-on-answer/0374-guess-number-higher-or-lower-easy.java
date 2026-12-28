// LeetCode 374 — Guess Number Higher or Lower (Easy)
// https://leetcode.com/problems/guess-number-higher-or-lower/
//
// Approach: Plain binary search over the answer range [1, n]. The
// guess API is the feasibility check: guess(mid) returns -1 when the
// pick is lower than mid, 1 when it is higher, and 0 on a hit, so
// each answer discards half of the remaining range. Mid is computed
// as lo + (hi - lo) / 2 to avoid overflow when n is near 2^31 - 1.
// Time: O(log n).
// Space: O(1).

/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int lo = 1;
        int hi = n;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int result = guess(mid);
            if (result == 0) {
                return mid;
            } else if (result < 0) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return -1;
    }
}
