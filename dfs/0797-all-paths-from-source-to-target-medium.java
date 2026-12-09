// LeetCode 797 — All Paths From Source to Target (Medium)
// https://leetcode.com/problems/all-paths-from-source-to-target/
//
// Approach: depth-first search with backtracking on a directed acyclic
// graph. Start at node 0 carrying the current path. At each step, append
// the next node, recurse, then remove it (backtrack). When we reach the
// target node (n - 1), save a copy of the path. No visited set is needed:
// the graph is a DAG and every edge points to a higher-numbered node, so
// a path can never revisit a node it already contains.
// Time: O(2^n * n) — in the worst case the number of paths is exponential
// in n (n <= 15), and copying each path costs O(n).
// Space: O(n) — the recursion stack and the current path, excluding the
// output.

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(0);
        dfs(graph, 0, graph.length - 1, path, result);
        return result;
    }

    private void dfs(int[][] graph, int node, int target, List<Integer> path,
                     List<List<Integer>> result) {
        if (node == target) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int next : graph[node]) {
            path.add(next);
            dfs(graph, next, target, path, result);
            path.remove(path.size() - 1); // backtrack
        }
    }
}
