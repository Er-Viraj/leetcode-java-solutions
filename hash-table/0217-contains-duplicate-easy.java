// LeetCode 217 — Contains Duplicate (Easy)
// https://leetcode.com/problems/contains-duplicate/
//
// Approach: Walk the array once, adding each value to a HashSet. If a
// value is already in the set, it has appeared before, so return true.
// If the whole array passes with no repeat, return false.
// Time: O(n) average.
// Space: O(n).

import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }
}
