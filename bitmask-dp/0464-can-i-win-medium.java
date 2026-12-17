// LeetCode 464 — Can I Win (Medium)
// https://leetcode.com/problems/can-i-win/
//
// Approach: bitmask DP over which numbers are already used. Bit i of
// the mask means number i + 1 has been picked, so the mask alone tells
// us the running total (the sum of the picked numbers) and whose turn
// it is. dfs(mask, total) returns true if the player to move can force
// a win: try every unused number, win immediately if it reaches
// desiredTotal, otherwise win if the opponent loses from the new mask.
// Results are memoised per mask (maxChoosableInteger <= 20, so at most
// 2^20 states). If even picking everything cannot reach desiredTotal,
// the first player can never win.
// Time: O(2^m * m), where m = maxChoosableInteger.
// Space: O(2^m).

class Solution {
    private int maxChoosable;
    private int desired;
    private Boolean[] memo;

    public boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) {
            return true;
        }
        int totalSum = maxChoosableInteger * (maxChoosableInteger + 1) / 2;
        if (totalSum < desiredTotal) {
            return false;
        }
        maxChoosable = maxChoosableInteger;
        desired = desiredTotal;
        memo = new Boolean[1 << maxChoosableInteger];
        return dfs(0, 0);
    }

    private boolean dfs(int mask, int total) {
        if (memo[mask] != null) {
            return memo[mask];
        }
        for (int i = 0; i < maxChoosable; i++) {
            if ((mask & (1 << i)) != 0) {
                continue;
            }
            int pick = i + 1;
            if (total + pick >= desired || !dfs(mask | (1 << i), total + pick)) {
                memo[mask] = true;
                return true;
            }
        }
        memo[mask] = false;
        return false;
    }
}
