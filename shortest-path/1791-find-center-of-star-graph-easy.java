// LeetCode 1791 — Find Center of Star Graph (Easy)
// https://leetcode.com/problems/find-center-of-star-graph/
//
// Approach: in a star graph the centre is the only node that appears in
// every edge, so it must be one of the two ends of the first edge, and
// it is whichever of those two also appears in the second edge. No need
// to count degrees over the whole edge list.
// Time: O(1).
// Space: O(1).

class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];
        // The centre is in the second edge too; the leaf is not.
        if (edges[1][0] == a || edges[1][1] == a) {
            return a;
        }
        return b;
    }
}
