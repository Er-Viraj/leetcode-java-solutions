// LeetCode 997 — Find the Town Judge (Easy)
// https://leetcode.com/problems/find-the-town-judge/
//
// Approach: treat each trust pair [a, b] as a directed edge a -> b. The
// judge is the one person with in-degree n - 1 (everyone trusts them) and
// out-degree 0 (they trust nobody). One net score per person is enough:
// for each pair, subtract 1 from a's score (they trusted someone) and add
// 1 to b's score (they were trusted). Only the judge can reach n - 1,
// because anyone who trusts even one person loses at least 1 point.
// Time: O(n + t) — one pass over the t trust pairs, one scan of n people.
// Space: O(n) — one score per person.

class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] score = new int[n + 1]; // index 0 unused, labels are 1-based
        for (int[] pair : trust) {
            score[pair[0]]--; // trusts someone
            score[pair[1]]++; // is trusted
        }
        for (int i = 1; i <= n; i++) {
            if (score[i] == n - 1) {
                return i;
            }
        }
        return -1;
    }
}
