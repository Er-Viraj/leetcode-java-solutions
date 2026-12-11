// LeetCode 373 — Find K Pairs with Smallest Sums (Medium)
// https://leetcode.com/problems/find-k-pairs-with-smallest-sums/
//
// Approach: both arrays are sorted, so for each index i the smallest
// pair in row i is (nums1[i], nums2[0]). Seed a min-heap (ordered by
// pair sum) with the first pair of each row, up to k rows. Pop the
// smallest pair, record it, then push the next pair from the same row
// (i, j + 1) if there is one. Each pop advances one row by one step, so
// after k pops the k smallest sums have been collected, without ever
// generating all n1 * n2 pairs.
// Time: O(k log k) — k pops, each heap operation costs O(log k).
// Space: O(k) — the heap holds at most k in-flight pairs.

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();
        // Heap entries are {i, j, sum}, ordered by sum (smallest first).
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[2] - b[2]);
        int rows = Math.min(nums1.length, k);
        for (int i = 0; i < rows; i++) {
            minHeap.offer(new int[]{i, 0, nums1[i] + nums2[0]});
        }
        while (!minHeap.isEmpty() && result.size() < k) {
            int[] pair = minHeap.poll();
            int i = pair[0];
            int j = pair[1];
            result.add(List.of(nums1[i], nums2[j]));
            if (j + 1 < nums2.length) {
                minHeap.offer(new int[]{i, j + 1, nums1[i] + nums2[j + 1]});
            }
        }
        return result;
    }
}
