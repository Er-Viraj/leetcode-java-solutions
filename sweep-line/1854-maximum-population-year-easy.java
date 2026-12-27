// LeetCode 1854 — Maximum Population Year (Easy)
// https://leetcode.com/problems/maximum-population-year/
//
// Approach: Difference array over the bounded year range 1950..2050.
// A person is alive in the half-open interval [birth, death), so add
// +1 at the birth year and -1 at the death year. One left-to-right
// sweep keeps the running population; updating only on a strictly
// larger population returns the earliest year achieving the maximum.
// Time: O(n + Y), where Y = 101 years.
// Space: O(Y).

class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] diff = new int[102];
        for (int[] log : logs) {
            diff[log[0] - 1950]++;
            diff[log[1] - 1950]--;
        }

        int population = 0;
        int maxPopulation = 0;
        int answerYear = 1950;
        for (int i = 0; i <= 100; i++) {
            population += diff[i];
            if (population > maxPopulation) {
                maxPopulation = population;
                answerYear = 1950 + i;
            }
        }
        return answerYear;
    }
}
