// LeetCode 732 — My Calendar III (Hard)
// https://leetcode.com/problems/my-calendar-iii/
//
// Approach: Difference map over event endpoints. Booking [start, end)
// adds +1 at start and -1 at end in a TreeMap, so the map stays
// sorted by time even though coordinates reach 10^9. After each
// booking, sweep the endpoints in order keeping the running number
// of overlapping events; the largest running value seen is the
// maximum k-booking. Endpoints where the delta nets to zero are
// harmless and can stay in the map.
// Time: O(n) per book call (sweep over at most 2n endpoints),
// O(n^2) over n calls; at most 400 calls.
// Space: O(n).

import java.util.TreeMap;

class MyCalendarThree {
    private final TreeMap<Integer, Integer> diff = new TreeMap<>();

    public MyCalendarThree() {
    }

    public int book(int startTime, int endTime) {
        diff.merge(startTime, 1, Integer::sum);
        diff.merge(endTime, -1, Integer::sum);

        int active = 0;
        int maxActive = 0;
        for (int change : diff.values()) {
            active += change;
            maxActive = Math.max(maxActive, active);
        }
        return maxActive;
    }
}
