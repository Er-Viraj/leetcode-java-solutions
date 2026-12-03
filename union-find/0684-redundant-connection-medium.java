/**
 * LeetCode 684 - Redundant Connection (Medium)
 * Day 21 - Union Find
 *
 * Problem: A tree on n nodes labelled 1 to n has one extra edge
 * added, so the graph now has exactly one cycle. Given the n
 * edges in order, return an edge that can be removed so the
 * graph is a tree again; if several qualify, return the one that
 * occurs last in the input.
 * Example: edges = [[1,2],[1,3],[2,3]] -> [2,3].
 *
 * Approach: Process the edges in input order and maintain
 * Union-Find components. An edge is redundant exactly when its
 * two ends are already in the same component — adding it would
 * close the cycle. Because the graph has only one cycle, the
 * first edge whose ends are already connected is also the
 * cycle edge that appears last in the input, so return it at
 * once. Every other edge joins two separate components and is
 * unioned. Path compression keeps each find almost O(1).
 *
 * Time: O(n * a(n)) for n edges | Space: O(n) for the parent array
 */
class Solution {
    private int[] parent;

    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
        }
        for (int[] edge : edges) {
            int rootA = find(edge[0]);
            int rootB = find(edge[1]);
            if (rootA == rootB) {
                return edge;
            }
            parent[rootA] = rootB;
        }
        return new int[0];
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
