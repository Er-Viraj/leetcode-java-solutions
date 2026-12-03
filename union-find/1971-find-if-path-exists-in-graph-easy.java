/**
 * LeetCode 1971 - Find if Path Exists in Graph (Easy)
 * Day 21 - Union Find
 *
 * Problem: An undirected graph has n vertices labelled 0 to n - 1
 * and edges given as pairs. Return true if a path exists from
 * source to destination, false otherwise. 1 <= n <= 2 * 10^5.
 * Example: n = 3, edges = [[0,1],[1,2],[2,0]], source = 0,
 * destination = 2 -> true.
 *
 * Approach: Two vertices are connected by a path exactly when
 * they sit in the same connected component, and Union-Find is
 * the natural way to maintain components while edges stream in.
 * Start with every vertex as its own parent, union the two ends
 * of every edge (path compression keeps find almost O(1)), then
 * check whether source and destination share a root. A DFS/BFS
 * from source would also work in O(n + m); Union-Find is chosen
 * here because it is the day's topic and answers the question
 * with a single find comparison after one pass over the edges.
 *
 * Time: O(n + m * a(n)) for m edges, a(n) is the inverse Ackermann
 * function (effectively constant) | Space: O(n) for the parent array
 */
class Solution {
    private int[] parent;

    public boolean validPath(int n, int[][] edges, int source, int destination) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (int[] edge : edges) {
            union(edge[0], edge[1]);
        }
        return find(source) == find(destination);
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
