// LeetCode 207 — Course Schedule (Medium)
// https://leetcode.com/problems/course-schedule/
//
// Approach: Kahn's algorithm (topological sort by peeling). Build a
// directed edge b -> a for every prerequisite [a, b] and count each
// course's in-degree (how many prerequisites it is still waiting on).
// Queue every course with in-degree 0, take it, and decrement the
// in-degree of each course that depended on it, queueing any that reach
// 0. If we take all numCourses courses, the graph has no cycle and every
// course can be finished; courses stuck on a cycle never reach in-degree
// 0, so the taken count falls short.
// Time: O(V + E) — each course enters the queue once, each edge relaxed once.
// Space: O(V + E) — the adjacency list and the in-degree array.

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }
        int[] indegree = new int[numCourses];
        for (int[] pair : prerequisites) {
            int course = pair[0], prereq = pair[1];
            graph.get(prereq).add(course);
            indegree[course]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        int taken = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            taken++;
            for (int next : graph.get(course)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return taken == numCourses;
    }
}
