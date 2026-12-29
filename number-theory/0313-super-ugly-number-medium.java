// LeetCode 313 — Super Ugly Number (Medium)
// https://leetcode.com/problems/super-ugly-number/
//
// Approach: Generalise Ugly Number II to any set of primes: one
// pointer per prime into the list built so far. The next super ugly
// number is the smallest candidate ugly[pointer] * prime over all
// primes; advance every pointer that produced it so duplicates are
// skipped. Candidates use long to avoid overflow while comparing.
// Time: O(n * k), where k is the number of primes.
// Space: O(n + k).

class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;
        int[] ugly = new int[n];
        int[] pointers = new int[k];
        ugly[0] = 1;
        for (int i = 1; i < n; i++) {
            long next = Long.MAX_VALUE;
            for (int j = 0; j < k; j++) {
                long candidate = (long) ugly[pointers[j]] * primes[j];
                if (candidate < next) {
                    next = candidate;
                }
            }
            ugly[i] = (int) next;
            for (int j = 0; j < k; j++) {
                if ((long) ugly[pointers[j]] * primes[j] == next) {
                    pointers[j]++;
                }
            }
        }
        return ugly[n - 1];
    }
}
