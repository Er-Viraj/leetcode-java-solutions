// LeetCode 879 — Profitable Schemes (Hard)
// https://leetcode.com/problems/profitable-schemes/
//
// Approach: 0/1 knapsack with two constraints. dp[m][p] is the
// number of schemes using m members and earning profit p, where p
// is capped at minProfit (earning more than needed is the same as
// earning exactly minProfit for this count). Start with dp[0][0] = 1,
// the empty scheme. For each crime, walk members and profit
// downwards so the crime is taken at most once, adding its group
// size to m and its profit to p (capped). The answer sums
// dp[m][minProfit] over every allowed member count.
// Time: O(crimes * n * minProfit).
// Space: O(n * minProfit).

class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        final int MOD = 1_000_000_007;
        int[][] dp = new int[n + 1][minProfit + 1];
        dp[0][0] = 1;
        for (int crime = 0; crime < group.length; crime++) {
            int members = group[crime];
            int gain = profit[crime];
            for (int m = n; m >= members; m--) {
                for (int p = minProfit; p >= 0; p--) {
                    int capped = Math.min(minProfit, p + gain);
                    dp[m][capped] = (dp[m][capped] + dp[m - members][p]) % MOD;
                }
            }
        }
        int answer = 0;
        for (int m = 0; m <= n; m++) {
            answer = (answer + dp[m][minProfit]) % MOD;
        }
        return answer;
    }
}
