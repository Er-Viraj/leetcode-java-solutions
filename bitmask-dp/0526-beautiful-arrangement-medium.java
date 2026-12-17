// LeetCode 526 — Beautiful Arrangement (Medium)
// https://leetcode.com/problems/beautiful-arrangement/
//
// Approach: bitmask DP over which numbers are already placed. Bit i of
// the mask means number i + 1 is used, and the number of set bits is
// exactly how many positions are filled, so the next position to fill
// is popcount(mask) + 1 — no separate position index is needed.
// dfs(mask) counts the completions: try every unused number j, keep it
// only if j divides the position or the position divides j, and add
// the completions of the extended mask. Memoised per mask (n <= 15).
// Time: O(n * 2^n).
// Space: O(2^n).

class Solution {
    private int n;
    private int[] memo;

    public int countArrangement(int n) {
        this.n = n;
        memo = new int[1 << n];
        java.util.Arrays.fill(memo, -1);
        return dfs(0);
    }

    private int dfs(int mask) {
        int placed = Integer.bitCount(mask);
        if (placed == n) {
            return 1;
        }
        if (memo[mask] != -1) {
            return memo[mask];
        }
        int position = placed + 1;
        int ways = 0;
        for (int j = 1; j <= n; j++) {
            if ((mask & (1 << (j - 1))) != 0) {
                continue;
            }
            if (j % position == 0 || position % j == 0) {
                ways += dfs(mask | (1 << (j - 1)));
            }
        }
        memo[mask] = ways;
        return ways;
    }
}
