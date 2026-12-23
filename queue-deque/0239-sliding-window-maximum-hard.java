// LeetCode 239 — Sliding Window Maximum (Hard)
// https://leetcode.com/problems/sliding-window-maximum/
//
// Approach: Monotonic deque of indices whose values are in decreasing
// order, so the front index always holds the maximum of the current
// window. For each new index i: drop the front if it fell out of the
// window (index <= i - k), then drop from the back every index whose
// value is <= nums[i] — those can never be a window maximum again while
// nums[i] is present. Add i at the back; once the first full window is
// reached (i >= k - 1), the front value is that window's answer.
// Each index enters and leaves the deque once.
// Time: O(n).
// Space: O(k) for the deque.

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            if (i >= k - 1) {
                ans[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return ans;
    }
}
