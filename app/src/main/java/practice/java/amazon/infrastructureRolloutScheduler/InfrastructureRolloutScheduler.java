package practice.java.amazon.infrastructureRolloutScheduler;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class InfrastructureRolloutScheduler {
    public int earliestCompletionTime(int[] durations, int[][] dependencies) {
        int n = durations.length;

        // 1. Build adjacency list
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // 2. Build graph and indegrees
        int[] indegree = new int[n];

        for (int[] dep : dependencies) {
            int task = dep[0];
            int prereq = dep[1];

            graph.get(prereq).add(task);
            indegree[task]++;
        }

        // 3. Initialize earliest finish times
        int[] finish = Arrays.copyOf(durations, n);

        // 4. Enqueue tasks with no prerequisites
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // 5. Kahn's algorithm + DP
        int processed = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            processed++;

            for (int neighbor : graph.get(node)) {
                finish[neighbor] = Math.max(
                        finish[neighbor],
                        finish[node] + durations[neighbor]);

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // Detect circular dependencies
        if (processed != n) {
            throw new IllegalArgumentException("Cycle detected");
        }

        // 6. Project finishes when its last task finishes
        int result = 0;
        for (int time : finish) {
            result = Math.max(result, time);
        }

        return result;
    }
}

/*
 * - durations[i] — The number of hours task i takes.
 * - dependencies[i] — A pair [taskId, prerequisiteId], meaning the task cannot
 * start until its prerequisite finishes.
 * - Task IDs range from 0 to durations.length - 1.
 */
