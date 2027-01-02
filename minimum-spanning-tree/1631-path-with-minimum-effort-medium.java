// LeetCode 1631. Path With Minimum Effort (Medium)
// Approach: Kruskal's algorithm. Treat each pair of neighbouring cells as an
// edge weighted by the absolute height difference. Adding edges cheapest
// first, the moment the start and target cells land in the same component,
// the current edge weight is the smallest possible maximum step, which is
// exactly the minimum effort.
// Time: O(m * n * log(m * n)), Space: O(m * n)
import java.util.ArrayList;
import java.util.List;

class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        if (rows == 1 && cols == 1) {
            return 0;
        }

        List<int[]> edges = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int id = r * cols + c;
                if (r + 1 < rows) {
                    edges.add(new int[]{Math.abs(heights[r][c] - heights[r + 1][c]), id, id + cols});
                }
                if (c + 1 < cols) {
                    edges.add(new int[]{Math.abs(heights[r][c] - heights[r][c + 1]), id, id + 1});
                }
            }
        }
        edges.sort((a, b) -> Integer.compare(a[0], b[0]));

        int[] parent = new int[rows * cols];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }
        for (int[] edge : edges) {
            union(parent, edge[1], edge[2]);
            if (find(parent, 0) == find(parent, rows * cols - 1)) {
                return edge[0];
            }
        }
        return 0;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    private void union(int[] parent, int a, int b) {
        parent[find(parent, a)] = find(parent, b);
    }
}
