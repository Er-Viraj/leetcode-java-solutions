// LeetCode 210 — Course Schedule II (Medium)
// https://leetcode.com/problems/course-schedule-ii/
//
// Approach: same Kahn's algorithm as Course Schedule (207), but record
// the order courses are taken instead of just counting them. The pop
// order from the queue is a valid topological order: every course leaves
// the queue only after all its prerequisites have already left it. If
// the order ends up shorter than numCourses, a cycle blocked some
// courses, so return an empty array; otherwise return the order.
// Time: O(V + E) — each course enters the queue once, each edge relaxed once.
// Space: O(V + E) — the adjacency list, in-degree array and output order.

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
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

        int[] order = new int[numCourses];
        int placed = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[placed++] = course;
            for (int next : graph.get(course)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return placed == numCourses ? order : new int[0];
    }
}
