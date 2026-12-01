/**
 * LeetCode 42 - Trapping Rain Water (Hard)
 * Day 19 - Prefix Sum
 *
 * Problem: Given n non-negative integers representing an
 * elevation map where each bar has width 1, compute how
 * much rain water is trapped after raining.
 * Example: height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 * -> 6
 * Constraints: 1 <= n <= 2 * 10^4, 0 <= height[i] <= 10^5.
 *
 * Approach: Work column by column, not basin by basin.
 * The water above bar i is held in by the tallest bar to
 * its left and the tallest bar to its right; it rises to
 * the shorter of the two and the bar itself displaces its
 * own height: water[i] = min(leftMax[i], rightMax[i])
 * - height[i]. Precomputing both max arrays is O(n)
 * time and O(n) space, but the two-pointer version gets
 * O(1) space with the same idea: walk two pointers in
 * from the ends, tracking the tallest bar seen from each
 * side. At each step process the side with the shorter
 * max — if leftMax < rightMax, the right side is
 * guaranteed to be at least as tall as leftMax, so the
 * water at the left pointer is decided entirely by
 * leftMax and we can settle it now. Update the max
 * before adding, so a new tallest bar simply adds 0
 * and the amount is never negative.
 *
 * Time: O(n) — each bar is visited once
 * Space: O(1) — only the two maxima and the pointers
 */
class Solution {
    public int trap(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                // Left side is the bottleneck: the right wall is
                // at least this tall, so leftMax decides the level.
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                // Right side is the bottleneck, mirror image.
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }
}
