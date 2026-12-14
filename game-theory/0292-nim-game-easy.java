// LeetCode 292 — Nim Game (Easy)
// https://leetcode.com/problems/nim-game/
//
// Approach: losing positions are exactly the multiples of 4. With 1-3
// stones you take them all and win; with 4 whatever you take (1-3)
// leaves 1-3 for the opponent, who takes the rest. From any non-multiple
// of 4, take n % 4 stones to hand the opponent a multiple of 4, then
// always answer their take of k with 4 - k so each pair of moves removes
// exactly 4 and you take the last stone.
// Time: O(1).
// Space: O(1).

class Solution {
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
}
