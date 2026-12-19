// LeetCode 1220 — Count Vowels Permutation (Hard)
// https://leetcode.com/problems/count-vowels-permutation/
//
// Approach: Count strings by their last vowel. The follow rules are
// a -> e, e -> a/i, i -> a/e/o/u, o -> i/u, u -> a, so reading them
// backwards, a string ending in a extends one ending in e, i or u; ending
// in e extends a or i; ending in i extends e or o; ending in o extends i;
// ending in u extends i or o. Five counters, advanced n - 1 times from the
// length-1 strings, everything modulo 1e9 + 7.
// Time: O(n).
// Space: O(1).

class Solution {
    public int countVowelPermutation(int n) {
        final int MOD = 1_000_000_007;
        long a = 1, e = 1, i = 1, o = 1, u = 1;
        for (int len = 1; len < n; len++) {
            long na = (e + i + u) % MOD;
            long ne = (a + i) % MOD;
            long ni = (e + o) % MOD;
            long no = i;
            long nu = (i + o) % MOD;
            a = na;
            e = ne;
            i = ni;
            o = no;
            u = nu;
        }
        return (int) ((a + e + i + o + u) % MOD);
    }
}
