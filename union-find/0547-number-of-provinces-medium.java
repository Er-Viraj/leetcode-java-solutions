/**
 * LeetCode 547 - Number of Provinces (Medium)
 * Day 21 - Union Find
 *
 * Problem: n cities are given as an n x n matrix isConnected,
 * where isConnected[i][j] = 1 means cities i and j are directly
 * connected. A province is a group of directly or indirectly
 * connected cities. Return the number of provinces.
 * Example: [[1,1,0],[1,1,0],[0,0,1]] -> 2.
 *
 * Approach: A province is a connected component of the graph
 * described by the matrix, so counting provinces is counting
 * components. Union every pair (i, j) with isConnected[i][j] = 1
 * (the upper triangle is enough, the matrix is symmetric), then
 * count the distinct roots: a city is a component root exactly
 * when find(i) == i. Path compression keeps each find almost O(1).
 * A DFS from each unvisited city would give the same O(n^2) time,
 * but Union-Find states the "merge connected cities" idea directly.
 *
 * Time: O(n^2 * a(n)) scanning the matrix | Space: O(n) for the
 * parent array
 */
class Solution {
    private int[] parent;

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isConnected[i][j] == 1) {
                    union(i, j);
                }
            }
        }
        int provinces = 0;
        for (int i = 0; i < n; i++) {
            if (find(i) == i) {
                provinces++;
            }
        }
        return provinces;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
