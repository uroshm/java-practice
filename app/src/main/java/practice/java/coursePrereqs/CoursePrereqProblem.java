package practice.java.coursePrereqs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class CoursePrereqProblem {

    public boolean canFinish(int numCourses, int[][] prereqs) {
        if (numCourses == 0)
            return false;

        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<Integer>());
        }

        int[] indegree = new int[numCourses];
        for (int j = 0; j < prereqs.length; j++) {
            var combo = prereqs[j];
            graph.get(combo[1]).add(combo[0]);
            indegree[combo[0]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int z = 0; z < indegree.length; z++) {
            if (indegree[z] == 0)
                queue.add(z);
        }

        List<Integer> courseList = new ArrayList<Integer>();
        while (!queue.isEmpty()) {
            var course = queue.poll();
            courseList.add(course);

            for (var prereq : graph.get(course)) {
                indegree[prereq]--;
                if (indegree[prereq] == 0)
                    queue.add(prereq);
            }
        }

        return courseList.size() == numCourses;
    }
}
