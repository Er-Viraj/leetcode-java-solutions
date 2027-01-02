// LeetCode 1489. Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree (Hard)
// Approach: Kruskal's algorithm run once per edge. First compute the baseline
// MST weight. For each edge, rerun Kruskal with that edge banned: if the tree
// gets heavier (or cannot be built), the edge is critical. Otherwise rerun
// Kruskal with that edge forced in first: if the weight still equals the
// baseline, the edge can appear in some MST, so it is pseudo-critical.
// Time: O(E^2 * alpha(V)), Space: O(V + E)
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        int m = edges.length;
        int[][] sorted = new int[m][4];
        for (int i = 0; i < m; i++) {
            sorted[i] = new int[]{edges[i][0], edges[i][1], edges[i][2], i};
        }
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));

        int baseline = kruskal(n, sorted, -1, -1);
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudoCritical = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int without = kruskal(n, sorted, i, -1);
            if (without > baseline) {
                critical.add(i);
            } else if (kruskal(n, sorted, -1, i) == baseline) {
                pseudoCritical.add(i);
            }
        }
        return Arrays.asList(critical, pseudoCritical);
    }

    // MST weight with edge `banned` skipped, or edge `forced` taken first.
    // Returns Integer.MAX_VALUE when no spanning tree can be built.
    private int kruskal(int n, int[][] sorted, int banned, int forced) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int weight = 0;
        int taken = 0;
        if (forced != -1) {
            for (int[] edge : sorted) {
                if (edge[3] == forced) {
                    union(parent, edge[0], edge[1]);
                    weight += edge[2];
                    taken++;
                    break;
                }
            }
        }
        for (int[] edge : sorted) {
            if (edge[3] == banned || edge[3] == forced) {
                continue;
            }
            if (find(parent, edge[0]) != find(parent, edge[1])) {
                union(parent, edge[0], edge[1]);
                weight += edge[2];
                taken++;
            }
        }
        return taken == n - 1 ? weight : Integer.MAX_VALUE;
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
