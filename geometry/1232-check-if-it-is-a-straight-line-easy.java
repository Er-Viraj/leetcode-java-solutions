// LeetCode 1232 — Check If It Is a Straight Line (Easy)
// https://leetcode.com/problems/check-if-it-is-a-straight-line/
//
// Approach: The first two points fix the direction (dx, dy). Every other
// point lies on the same line exactly when its vector from the first point
// is parallel to that direction, i.e. the cross product is zero. Using
// cross multiplication avoids division, so vertical lines need no special
// case and there is no floating-point error.
// Time: O(n) for one pass over the points.
// Space: O(1).

class Solution {
    public boolean checkStraightLine(int[][] coordinates) {
        int x0 = coordinates[0][0];
        int y0 = coordinates[0][1];
        int dx = coordinates[1][0] - x0;
        int dy = coordinates[1][1] - y0;
        for (int i = 2; i < coordinates.length; i++) {
            int x = coordinates[i][0] - x0;
            int y = coordinates[i][1] - y0;
            if ((long) x * dy != (long) y * dx) {
                return false;
            }
        }
        return true;
    }
}
