/**
 * LeetCode 1480 - Running Sum of 1d Array (Easy)
 * Day 19 - Prefix Sum
 *
 * Problem: Given an array nums, return an array where
 * runningSum[i] = sum(nums[0]..nums[i]).
 * Example: nums = [1, 2, 3, 4] -> [1, 3, 6, 10]
 * Constraints: 1 <= nums.length <= 1000,
 * -10^6 <= nums[i] <= 10^6.
 *
 * Approach: A running sum is a prefix sum. Each entry builds
 * on the one before it: runningSum[i] = runningSum[i - 1]
 * + nums[i]. So walk the array once from index 1 and add the
 * previous position into the current one, in place. There is
 * nothing to look up and nothing to store besides the array
 * itself — the answer for index i is finished the moment we
 * reach it, because every earlier prefix is already written.
 * Start at i = 1 (index 0 is already its own prefix sum) and
 * never read out of bounds.
 *
 * Time: O(n) — one pass over the array
 * Space: O(1) — in place, no extra array
 */
class Solution {
    public int[] runningSum(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }
        return nums;
    }
}
