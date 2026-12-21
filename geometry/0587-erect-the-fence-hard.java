// LeetCode 587 — Erect the Fence (Hard)
// https://leetcode.com/problems/erect-the-fence/
//
// Approach: Convex hull with Andrew's monotone chain. Sort points by x then
// y, then build the lower and upper hulls. A point is popped only on a
// strictly clockwise turn (cross product < 0), so collinear points on the
// boundary are kept — the fence must include every tree on the edge.
// Time: O(n log n) for the sort, then a linear hull pass.
// Space: O(n) for the hull.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public int[][] outerTrees(int[][] trees) {
        int n = trees.length;
        if (n <= 1) {
            return trees;
        }
        Arrays.sort(trees, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        List<int[]> hull = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            while (hull.size() >= 2
                    && cross(hull.get(hull.size() - 2), hull.get(hull.size() - 1), trees[i]) < 0) {
                hull.remove(hull.size() - 1);
            }
            hull.add(trees[i]);
        }
        int lowerSize = hull.size();
        for (int i = n - 2; i >= 0; i--) {
            while (hull.size() > lowerSize
                    && cross(hull.get(hull.size() - 2), hull.get(hull.size() - 1), trees[i]) < 0) {
                hull.remove(hull.size() - 1);
            }
            hull.add(trees[i]);
        }
        // The last point repeats the first; drop it, and remove duplicates
        // that appear when all points are collinear.
        hull.remove(hull.size() - 1);
        List<int[]> result = new ArrayList<>();
        for (int[] point : hull) {
            boolean seen = false;
            for (int[] kept : result) {
                if (kept[0] == point[0] && kept[1] == point[1]) {
                    seen = true;
                    break;
                }
            }
            if (!seen) {
                result.add(point);
            }
        }
        return result.toArray(new int[0][]);
    }

    private long cross(int[] o, int[] a, int[] b) {
        return (long) (a[0] - o[0]) * (b[1] - o[1])
                - (long) (a[1] - o[1]) * (b[0] - o[0]);
    }
}
