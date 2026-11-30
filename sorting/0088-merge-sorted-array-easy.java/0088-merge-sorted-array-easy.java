/**
 * LeetCode 88 - Merge Sorted Array (Easy)
 * Day 18 - Sorting
 *
 * Problem: You are given two integer arrays nums1 and nums2, sorted
 * in non-decreasing order, and two integers m and n, the number of
 * elements in nums1 and nums2 respectively. Merge nums2 into nums1
 * as one sorted array, in place. nums1 has length m + n, with the
 * last n elements set to 0 as placeholders.
 * Example: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
 *          -> [1,2,2,3,5,6]
 *
 * Approach: Merge from the back. Merging from the front would
 * overwrite values in nums1 that we still need to read, but the
 * tail of nums1 is empty space, so fill it from the largest value
 * downwards. Keep three pointers: i at the last real element of
 * nums1 (m - 1), j at the last element of nums2 (n - 1), and k at
 * the last slot of nums1 (m + n - 1). At each step place the
 * larger of nums1[i] and nums2[j] at k and move that pointer and
 * k one step left. Loop while j >= 0 only: once nums2 is fully
 * placed, whatever is left in nums1 is already sorted and already
 * in the right place, so there is nothing more to do. If nums1
 * runs out first (i < 0), the else-branch keeps copying the
 * remaining nums2 values across.
 *
 * Time: O(m + n) — each element is written exactly once
 * Space: O(1) — in place, no extra array
 */
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1; // last real value in nums1
        int j = n - 1; // last value in nums2
        int k = m + n - 1; // last slot of nums1 (empty space)

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }
}
