// LeetCode 451. Sort Characters By Frequency (Medium)
// Approach: Bucket sort by frequency. Count each character (letters and
// digits, so ASCII-sized table), drop every distinct character into the
// bucket matching its count, then read buckets from highest count down,
// appending each character count times.
// Time: O(n), Space: O(n)
import java.util.ArrayList;
import java.util.List;

class Solution {
    public String frequencySort(String s) {
        int n = s.length();
        int[] count = new int[128];
        for (int i = 0; i < n; i++) {
            count[s.charAt(i)]++;
        }

        List<Character>[] buckets = new ArrayList[n + 1];
        for (int c = 0; c < count.length; c++) {
            if (count[c] > 0) {
                if (buckets[count[c]] == null) {
                    buckets[count[c]] = new ArrayList<>();
                }
                buckets[count[c]].add((char) c);
            }
        }

        StringBuilder sb = new StringBuilder(n);
        for (int freq = n; freq >= 1; freq--) {
            if (buckets[freq] != null) {
                for (char ch : buckets[freq]) {
                    for (int i = 0; i < freq; i++) {
                        sb.append(ch);
                    }
                }
            }
        }
        return sb.toString();
    }
}
