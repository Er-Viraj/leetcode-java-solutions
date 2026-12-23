// LeetCode 933 — Number of Recent Calls (Easy)
// https://leetcode.com/problems/number-of-recent-calls/
//
// Approach: Keep the ping times in a queue, oldest at the front. Pings
// arrive in increasing time, so on each ping(t) we add t and drop from the
// front every time older than t - 3000. Whatever is left in the queue is
// exactly the pings inside [t - 3000, t], so the queue size is the answer.
// Each ping enters and leaves the queue once.
// Time: O(1) amortised per ping.
// Space: O(w), w = pings inside the current 3000 ms window.

import java.util.ArrayDeque;
import java.util.Queue;

class RecentCounter {
    private final Queue<Integer> times;

    public RecentCounter() {
        times = new ArrayDeque<>();
    }

    public int ping(int t) {
        times.offer(t);
        while (times.peek() < t - 3000) {
            times.poll();
        }
        return times.size();
    }
}
