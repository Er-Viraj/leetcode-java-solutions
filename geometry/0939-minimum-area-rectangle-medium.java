// LeetCode 939 — Minimum Area Rectangle (Medium)
// https://leetcode.com/problems/minimum-area-rectangle/
//
// Approach: Group points by x-coordinate, keeping the set of y values in
// each column. For every pair of columns, the y values they share are the
// possible top/bottom edges; consecutive shared y values give the smallest
// height for that column pair, so the area is width times that gap. Track
// the minimum over all column pairs.
// Time: O(n^2) worst case over column pairs and their shared y values.
// Space: O(n) for the grouped points.

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Solution {
    public int minAreaRect(int[][] points) {
        Map<Integer, Set<Integer>> columns = new HashMap<>();
        for (int[] point : points) {
            columns.computeIfAbsent(point[0], k -> new HashSet<>()).add(point[1]);
        }
        List<Integer> xs = new ArrayList<>(columns.keySet());
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < xs.size(); i++) {
            for (int j = i + 1; j < xs.size(); j++) {
                int width = Math.abs(xs.get(i) - xs.get(j));
                if (width >= best) {
                    continue;
                }
                Set<Integer> a = columns.get(xs.get(i));
                Set<Integer> b = columns.get(xs.get(j));
                List<Integer> shared = new ArrayList<>();
                for (int y : a) {
                    if (b.contains(y)) {
                        shared.add(y);
                    }
                }
                if (shared.size() < 2) {
                    continue;
                }
                Collections.sort(shared);
                for (int k = 1; k < shared.size(); k++) {
                    int height = shared.get(k) - shared.get(k - 1);
                    best = Math.min(best, width * height);
                }
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}
