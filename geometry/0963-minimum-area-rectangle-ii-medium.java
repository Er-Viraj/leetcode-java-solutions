// LeetCode 963 — Minimum Area Rectangle II (Medium)
// https://leetcode.com/problems/minimum-area-rectangle-ii/
//
// Approach: The rectangle can be rotated, so try every point A as the
// right-angle corner and every pair of other points B, C as its neighbours.
// AB and AC must be perpendicular (dot product zero); then the fourth
// corner is forced to D = B + C - A. If D is also in the point set, the
// area is the product of the two side lengths. Keep the minimum.
// Time: O(n^3) — one corner times all pairs of neighbours (n <= 50).
// Space: O(n) for the point set.

import java.util.HashSet;
import java.util.Set;

class Solution {
    public double minAreaFreeRect(int[][] points) {
        Set<Long> pointSet = new HashSet<>();
        for (int[] point : points) {
            pointSet.add(encode(point[0], point[1]));
        }
        double best = Double.MAX_VALUE;
        int n = points.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j == i) {
                    continue;
                }
                int abx = points[j][0] - points[i][0];
                int aby = points[j][1] - points[i][1];
                for (int k = j + 1; k < n; k++) {
                    if (k == i) {
                        continue;
                    }
                    int acx = points[k][0] - points[i][0];
                    int acy = points[k][1] - points[i][1];
                    if ((long) abx * acx + (long) aby * acy != 0) {
                        continue;
                    }
                    int dx = points[j][0] + points[k][0] - points[i][0];
                    int dy = points[j][1] + points[k][1] - points[i][1];
                    if (!pointSet.contains(encode(dx, dy))) {
                        continue;
                    }
                    double side1 = Math.sqrt((long) abx * abx + (long) aby * aby);
                    double side2 = Math.sqrt((long) acx * acx + (long) acy * acy);
                    best = Math.min(best, side1 * side2);
                }
            }
        }
        return best == Double.MAX_VALUE ? 0 : best;
    }

    private long encode(int x, int y) {
        return ((long) x << 32) | (y & 0xffffffffL);
    }
}
