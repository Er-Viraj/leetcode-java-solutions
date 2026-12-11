// LeetCode 295 — Find Median from Data Stream (Hard)
// https://leetcode.com/problems/find-median-from-data-stream/
//
// Approach: two heaps split the stream at the median. lo is a
// max-heap holding the lower half, hi a min-heap holding the upper
// half, with lo always the same size as hi or one element bigger.
// To add a number, push it into lo, move lo's largest into hi, and
// if hi has grown bigger than lo, move hi's smallest back into lo.
// Then the median is lo's top when the count is odd, or the average
// of the two tops when it is even.
// Time: O(log n) per addNum, O(1) per findMedian.
// Space: O(n) — every number lives in one of the two heaps.

import java.util.Collections;
import java.util.PriorityQueue;

class MedianFinder {
    private final PriorityQueue<Integer> lo; // max-heap, lower half
    private final PriorityQueue<Integer> hi; // min-heap, upper half

    public MedianFinder() {
        lo = new PriorityQueue<>(Collections.reverseOrder());
        hi = new PriorityQueue<>();
    }

    public void addNum(int num) {
        lo.offer(num);
        hi.offer(lo.poll());
        if (hi.size() > lo.size()) {
            lo.offer(hi.poll());
        }
    }

    public double findMedian() {
        if (lo.size() > hi.size()) {
            return lo.peek();
        }
        return (lo.peek() + hi.peek()) / 2.0;
    }
}
