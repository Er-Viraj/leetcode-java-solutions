// LeetCode 1483 — Kth Ancestor of a Tree Node (Hard)
// https://leetcode.com/problems/kth-ancestor-of-a-tree-node/
//
// Approach: Binary lifting. Precompute up[j][i] = the ancestor of node
// i that is 2^j steps above it (or -1 if there is none), using
// up[j][i] = up[j-1][ up[j-1][i] ]. A query decomposes k in binary and
// applies one jump per set bit, returning -1 as soon as a jump falls
// off the root.
// Time: O(n log n) to build, O(log k) per query.
// Space: O(n log n).

class TreeAncestor {
    private static final int LOG = 17;
    private final int[][] up;

    public TreeAncestor(int n, int[] parent) {
        up = new int[LOG][n];
        for (int i = 0; i < n; i++) {
            up[0][i] = parent[i];
        }
        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {
                int mid = up[j - 1][i];
                up[j][i] = (mid == -1) ? -1 : up[j - 1][mid];
            }
        }
    }

    public int getKthAncestor(int node, int k) {
        int cur = node;
        for (int j = 0; j < LOG && cur != -1; j++) {
            if ((k & (1 << j)) != 0) {
                cur = up[j][cur];
            }
        }
        return cur;
    }
}
