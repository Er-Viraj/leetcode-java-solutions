// LeetCode 1584. Min Cost to Connect All Points (Medium)
// Approach: Prim's algorithm on the complete graph where every pair of points
// is an edge weighted by Manhattan distance. Keep, for each point outside the
// tree, the cheapest edge connecting it to the tree; repeatedly add the
// cheapest such point and relax the rest. The dense O(n^2) form needs no heap
// and no explicit edge list.
// Time: O(n^2), Space: O(n)
class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] minDist = new int[n];
        boolean[] inTree = new boolean[n];
        java.util.Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;

        int total = 0;
        for (int added = 0; added < n; added++) {
            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!inTree[i] && (u == -1 || minDist[i] < minDist[u])) {
                    u = i;
                }
            }
            inTree[u] = true;
            total += minDist[u];
            for (int v = 0; v < n; v++) {
                if (!inTree[v]) {
                    int cost = Math.abs(points[u][0] - points[v][0])
                            + Math.abs(points[u][1] - points[v][1]);
                    minDist[v] = Math.min(minDist[v], cost);
                }
            }
        }
        return total;
    }
}
