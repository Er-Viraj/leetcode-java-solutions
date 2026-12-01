/**
 * LeetCode 238 - Product of Array Except Self (Medium)
 * Day 19 - Prefix Sum
 *
 * Problem: Given an integer array nums, return an array
 * answer such that answer[i] is the product of all the
 * elements of nums except nums[i]. No division allowed,
 * O(n) time. Follow-up: O(1) extra space.
 * Example: nums = [1, 2, 3, 4] -> [24, 12, 8, 6]
 * Example: nums = [-1, 1, 0, -3, 3] -> [0, 0, 9, 0, 0]
 * Constraints: 2 <= nums.length <= 10^5,
 * -30 <= nums[i] <= 30, and every prefix or suffix
 * product fits in a 32-bit integer.
 *
 * Approach: Split each answer into its left and right
 * parts: answer[i] = (product of nums[0..i-1]) times
 * (product of nums[i+1..n-1]). Each side is a prefix /
 * suffix product, so both can be built in one pass each.
 * First pass left to right: write the running left
 * product directly into answer[i], then multiply the
 * running product by nums[i]. Second pass right to
 * left: keep a single running right product, multiply
 * it into answer[i], then multiply it by nums[i]. No
 * division anywhere, so zeros need no special case: a
 * single zero makes every answer 0 except the zero's
 * own, and the left-times-right product gets that right
 * with no if statements.
 *
 * Time: O(n) — two linear passes
 * Space: O(1) extra — the output array does not count
 */
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        // Left products: answer[i] = product of nums[0..i-1].
        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            answer[i] = leftProduct;
            leftProduct *= nums[i];
        }

        // Right products: multiply in the product of nums[i+1..n-1].
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= rightProduct;
            rightProduct *= nums[i];
        }
        return answer;
    }
}
