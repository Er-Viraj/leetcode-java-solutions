// LeetCode 315 — Count of Smaller Numbers After Self (Hard)
// https://leetcode.com/problems/count-of-smaller-numbers-after-self/
//
// Approach: merge sort while counting. Keep an index array alongside
// the values so each element remembers its original position. During
// the merge step, when an element from the left half is placed, every
// right-half element already placed is smaller than it and originally
// sat after it — add that count to its answer. Equal elements take
// from the left first, so equals are never counted as smaller.
// Time: O(n log n) — one merge sort pass.
// Space: O(n) — index array, merge buffer and the answer array.

import java.util.ArrayList;
import java.util.List;

class Solution {
    private int[] nums;
    private int[] index;
    private int[] buffer;
    private int[] counts;

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        this.nums = nums;
        this.index = new int[n];
        this.buffer = new int[n];
        this.counts = new int[n];
        for (int i = 0; i < n; i++) {
            index[i] = i;
        }

        mergeSort(0, n - 1);

        List<Integer> result = new ArrayList<>(n);
        for (int c : counts) {
            result.add(c);
        }
        return result;
    }

    private void mergeSort(int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = lo + (hi - lo) / 2;
        mergeSort(lo, mid);
        mergeSort(mid + 1, hi);

        int i = lo;
        int j = mid + 1;
        int t = lo;
        int rightTaken = 0;
        while (i <= mid && j <= hi) {
            if (nums[index[i]] <= nums[index[j]]) {
                counts[index[i]] += rightTaken;
                buffer[t++] = index[i++];
            } else {
                rightTaken++;
                buffer[t++] = index[j++];
            }
        }
        while (i <= mid) {
            counts[index[i]] += rightTaken;
            buffer[t++] = index[i++];
        }
        while (j <= hi) {
            buffer[t++] = index[j++];
        }
        System.arraycopy(buffer, lo, index, lo, hi - lo + 1);
    }
}
