// LeetCode 703 — Kth Largest Element in a Stream (Easy)
// https://leetcode.com/problems/kth-largest-element-in-a-stream/
//
// Approach: keep a min-heap of exactly the k largest numbers seen so
// far. Every new number is pushed in; if the heap grows past k, the
// smallest element is popped, so the heap root is always the kth
// largest. The initial array is fed through add() one number at a time,
// which also handles the case where nums has fewer than k elements.
// Time: O(n log k) for the constructor (n = nums.length), O(log k) per add.
// Space: O(k) — the heap never holds more than k numbers.

import java.util.PriorityQueue;

class KthLargest {
    private final PriorityQueue<Integer> minHeap;
    private final int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        minHeap.offer(val);
        if (minHeap.size() > k) {
            minHeap.poll();
        }
        return minHeap.peek();
    }
}
