// LeetCode 1670 — Design Front Middle Back Queue (Medium)
// https://leetcode.com/problems/design-front-middle-back-queue/
//
// Approach: Split the queue into two deques: left holds the front half,
// right holds the back half. We keep the invariant
// left.size() == right.size() or left.size() == right.size() + 1, so the
// frontmost middle element is always the last element of left, and every
// operation only touches a deque end. After each push/pop we rebalance by
// moving one element across the boundary if the invariant broke.
// pushMiddle is the subtle one: when left is one bigger than right, its
// last element (the old middle) first moves to the front of right, then
// the new value becomes the last of left, i.e. the new frontmost middle.
// Time: O(1) for every operation.
// Space: O(n) for the stored elements.

import java.util.ArrayDeque;
import java.util.Deque;

class FrontMiddleBackQueue {
    private final Deque<Integer> left;
    private final Deque<Integer> right;

    public FrontMiddleBackQueue() {
        left = new ArrayDeque<>();
        right = new ArrayDeque<>();
    }

    public void pushFront(int val) {
        left.offerFirst(val);
        rebalance();
    }

    public void pushMiddle(int val) {
        if (left.size() > right.size()) {
            right.offerFirst(left.pollLast());
        }
        left.offerLast(val);
    }

    public void pushBack(int val) {
        right.offerLast(val);
        rebalance();
    }

    public int popFront() {
        if (left.isEmpty()) {
            return -1;
        }
        int val = left.pollFirst();
        rebalance();
        return val;
    }

    public int popMiddle() {
        if (left.isEmpty()) {
            return -1;
        }
        int val = left.pollLast();
        rebalance();
        return val;
    }

    public int popBack() {
        if (left.isEmpty()) {
            return -1;
        }
        int val = right.isEmpty() ? left.pollLast() : right.pollLast();
        rebalance();
        return val;
    }

    private void rebalance() {
        if (left.size() > right.size() + 1) {
            right.offerFirst(left.pollLast());
        } else if (left.size() < right.size()) {
            left.offerLast(right.pollFirst());
        }
    }
}
