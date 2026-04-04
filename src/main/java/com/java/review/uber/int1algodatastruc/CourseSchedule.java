package com.java.review.uber.int1algodatastruc;

import java.util.*;

/*
207. Course Schedule
Medium

There are a total of "numCourses" courses you have to take, labeled from "0" to "numCourses - 1".
 You are given an array "prerequisites" where "prerequisites[i] = [ai, bi]" indicates that
  you must take course "bi" first if you want to take course "ai".

    For example, the pair "[0, 1]", indicates that to take course "0" you have to first take course "1".

Return "true" if you can finish all courses. Otherwise, return "false".

 */

public class CourseSchedule {

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Build the graph (adjacency list) and calculate in-degrees
        Map<Integer, List<Integer>> adj = new HashMap<>();
        int[] inDegree = new int[numCourses];
        for (int[] pre : prerequisites) {
            int course = pre[0]; // Course to take
            int prerequisite = pre[1]; // Course to take first
            // Add edge from prerequisite to the course that requires it
            adj.computeIfAbsent(prerequisite, k -> new ArrayList<>()).add(course);
            inDegree[course]++;
        }

        // Initialize queue with courses having no prerequisites
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                q.add(i);
            }
        }

        int coursesTaken = 0;
        while (!q.isEmpty()) {
            int currentCourse = q.poll();
            coursesTaken++;

            // Check dependent courses
            if (adj.containsKey(currentCourse)) {
                for (int neighbor : adj.get(currentCourse)) {
                    inDegree[neighbor]--;
                    if (inDegree[neighbor] == 0) {
                        q.add(neighbor);
                    }
                }
            }
        }

        // If all courses were processed, return true. Otherwise, a cycle exists.
        return coursesTaken == numCourses;
    }

}
