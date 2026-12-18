// LeetCode 686 — Repeated String Match (Medium)
// https://leetcode.com/problems/repeated-string-match/
//
// Approach: repeat a just enough times to cover b, then check that string
// and one extra copy. Any occurrence of b inside endless repetitions of a
// starts within the first copy of a, so it ends within the copies needed
// to reach length b plus at most one more. If b is in neither the minimal
// repetition nor that plus one copy, no number of repetitions contains it.
// Time: O(n * m) worst case for the substring search, n and m the lengths
// of a and b; the built string is at most m + 2n characters.
// Space: O(m + n) for the built string.

class Solution {
    public int repeatedStringMatch(String a, String b) {
        int reps = (b.length() + a.length() - 1) / a.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < reps; i++) {
            sb.append(a);
        }
        if (sb.indexOf(b) >= 0) {
            return reps;
        }
        sb.append(a);
        if (sb.indexOf(b) >= 0) {
            return reps + 1;
        }
        return -1;
    }
}
