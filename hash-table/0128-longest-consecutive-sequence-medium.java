// LeetCode 128 — Longest Consecutive Sequence (Medium)
// https://leetcode.com/problems/longest-consecutive-sequence/
//
// Approach: Put every number in a HashSet. Only start counting from a
// number whose predecessor (num - 1) is absent — that number is the head
// of a run. Walk upward from each head while the next value exists.
// Every number is visited at most twice, so the total work stays linear
// even though there is a loop inside a loop.
// Time: O(n) average.
// Space: O(n).

import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int best = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int length = 1;
                while (set.contains(num + length)) {
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }
}
