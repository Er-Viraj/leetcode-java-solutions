/**
 * LeetCode 560 - Subarray Sum Equals K (Medium)
 * Day 19 - Prefix Sum
 *
 * Problem: Given an integer array nums (values may be
 * negative) and an integer k, return the number of
 * contiguous, non-empty subarrays whose sum equals k.
 * Example: nums = [1, 1, 1], k = 2 -> 2 (the subarrays
 * [1, 1] at indices 0..1 and 1..2).
 * Constraints: 1 <= nums.length <= 2 * 10^4,
 * -1000 <= nums[i] <= 1000, -10^7 <= k <= 10^7.
 *
 * Approach: A subarray sum is a difference of two prefix
 * sums. Let P[j] be the sum of the first j elements, so
 * sum(i..j) = P[j + 1] - P[i]. The subarray ending at j
 * sums to k exactly when P[i] = P[j + 1] - k for some
 * earlier prefix i. That turns the problem into Two Sum on
 * prefix sums: walk the array once keeping a running sum s
 * and a map from prefix sum to how many times it has been
 * seen, and at each step add map.get(s - k) to the answer.
 * Seed the map with {0: 1} so subarrays starting at index
 * 0 are counted, and look the value up BEFORE recording
 * the current prefix — otherwise with k = 0 a prefix would
 * match itself and count an empty subarray. A sliding
 * window does not work here because negatives break the
 * "grow raises the sum" rule.
 *
 * Time: O(n) — one pass, O(1) average map work per element
 * Space: O(n) — the map holds at most n + 1 prefix sums
 */
class Solution {
    public int subarraySum(int[] nums, int k) {
        // prefix sum -> how many times it has appeared so far.
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // empty prefix, sum 0

        int sum = 0;
        int count = 0;
        for (int num : nums) {
            sum += num;
            // Subarrays ending here with sum k need an earlier
            // prefix equal to sum - k.
            count += prefixCount.getOrDefault(sum - k, 0);
            prefixCount.put(sum, prefixCount.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
}
