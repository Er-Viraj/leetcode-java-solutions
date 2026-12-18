// LeetCode 187 — Repeated DNA Sequences (Medium)
// https://leetcode.com/problems/repeated-dna-sequences/
//
// Approach: rolling hash with two bits per base. A, C, G and T are encoded
// as 0, 1, 2 and 3, so a window of 10 bases fits in 20 bits and the code
// is one-to-one: equal codes mean equal sequences, no collision check
// needed. Each step shifts the code left by two bits, adds the new base
// and masks to the low 20 bits, dropping the base that left the window.
// A window is reported the second time its code is seen, and only then,
// so every repeated sequence appears exactly once in the answer.
// Time: O(n).
// Space: O(n) for the sets of seen and reported codes.

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        List<String> ans = new ArrayList<>();
        if (s.length() < 10) {
            return ans;
        }
        int[] code = new int[26];
        code['C' - 'A'] = 1;
        code['G' - 'A'] = 2;
        code['T' - 'A'] = 3;
        Set<Integer> seen = new HashSet<>();
        Set<Integer> reported = new HashSet<>();
        int mask = (1 << 20) - 1;
        int hash = 0;
        for (int i = 0; i < s.length(); i++) {
            hash = ((hash << 2) | code[s.charAt(i) - 'A']) & mask;
            if (i >= 9) {
                if (!seen.add(hash) && reported.add(hash)) {
                    ans.add(s.substring(i - 9, i + 1));
                }
            }
        }
        return ans;
    }
}
