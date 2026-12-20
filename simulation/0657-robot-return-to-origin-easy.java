// LeetCode 657 — Robot Return to Origin (Easy)
// https://leetcode.com/problems/robot-return-to-origin/
//
// Approach: Simulate the walk keeping only the current (x, y) position.
// 'R'/'L' move x by +1/-1 and 'U'/'D' move y by +1/-1. The robot is back
// at the origin exactly when both coordinates cancel out to zero, so the
// path itself never needs to be stored.
// Time: O(n) for one pass over the moves string.
// Space: O(1) — just the two coordinates.

class Solution {
    public boolean judgeCircle(String moves) {
        int x = 0;
        int y = 0;
        for (int i = 0; i < moves.length(); i++) {
            char move = moves.charAt(i);
            if (move == 'R') {
                x++;
            } else if (move == 'L') {
                x--;
            } else if (move == 'U') {
                y++;
            } else {
                y--;
            }
        }
        return x == 0 && y == 0;
    }
}
