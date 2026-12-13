// LeetCode 327 — Count of Range Sum (Hard)
// https://leetcode.com/problems/count-of-range-sum/
//
// Approach: prefix sums + merge sort counting. A subarray sum is
// prefix[j] - prefix[i] with i < j, so we need pairs (i, j), i < j,
// with lower <= prefix[j] - prefix[i] <= upper. Merge sort keeps both
// halves sorted; for each prefix[j] in the right half, two pointers
// slide over the left half to find the window of prefix[i] values in
// [prefix[j] - upper, prefix[j] - lower] — both pointers only move
// forward because the right half is sorted too. Prefix sums use long
// since n * nums[i] can overflow int.
// Time: O(n log n).
// Space: O(n) for the prefix array and the merge buffer.

class Solution {
    private long[] prefix;
    private long[] buffer;
    private int lower;
    private int upper;

    public int countRangeSum(int[] nums, int lower, int upper) {
        this.lower = lower;
        this.upper = upper;
        prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        buffer = new long[prefix.length];
        return count(0, prefix.length - 1);
    }

    private int count(int left, int right) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        int total = count(left, mid) + count(mid + 1, right);

        // Count cross pairs: i in [left, mid], j in [mid + 1, right].
        int lo = left;
        int hi = left;
        for (int j = mid + 1; j <= right; j++) {
            while (lo <= mid && prefix[lo] < prefix[j] - upper) {
                lo++;
            }
            while (hi <= mid && prefix[hi] <= prefix[j] - lower) {
                hi++;
            }
            total += hi - lo;
        }

        // Merge the two sorted halves.
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            buffer[k++] = prefix[i] <= prefix[j] ? prefix[i++] : prefix[j++];
        }
        while (i <= mid) {
            buffer[k++] = prefix[i++];
        }
        while (j <= right) {
            buffer[k++] = prefix[j++];
        }
        System.arraycopy(buffer, left, prefix, left, right - left + 1);
        return total;
    }
}
