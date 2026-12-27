// LeetCode 729 — My Calendar I (Medium)
// https://leetcode.com/problems/my-calendar-i/
//
// Approach: Keep accepted bookings in a TreeMap keyed by start time.
// For a new half-open interval [start, end), only two neighbours can
// conflict: the booking starting at or before start (it conflicts if
// it ends after start) and the first booking starting at or after
// start (it conflicts if it begins before end). Touching endpoints
// are fine because the intervals are half-open. If neither neighbour
// conflicts, insert the booking.
// Time: O(log n) per book call.
// Space: O(n).

import java.util.Map;
import java.util.TreeMap;

class MyCalendar {
    private final TreeMap<Integer, Integer> bookings = new TreeMap<>();

    public MyCalendar() {
    }

    public boolean book(int startTime, int endTime) {
        Map.Entry<Integer, Integer> previous = bookings.floorEntry(startTime);
        if (previous != null && previous.getValue() > startTime) {
            return false;
        }

        Map.Entry<Integer, Integer> next = bookings.ceilingEntry(startTime);
        if (next != null && next.getKey() < endTime) {
            return false;
        }

        bookings.put(startTime, endTime);
        return true;
    }
}
