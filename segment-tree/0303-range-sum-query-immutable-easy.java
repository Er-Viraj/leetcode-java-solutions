// LeetCode 303 — Range Sum Query - Immutable (Easy)
// https://leetcode.com/problems/range-sum-query-immutable/
//
// Approach: prefix sums. prefix[i + 1] is the sum of the first i + 1
// elements, so the sum of nums[left..right] is one subtraction:
// prefix[right + 1] - prefix[left]. The extra leading zero removes the
// special case for left == 0.
// Time: O(n) to build, O(1) per query.
// Space: O(n) for the prefix array.

class NumArray {
    private final int[] prefix;

    public NumArray(int[] nums) {
        prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }
}
