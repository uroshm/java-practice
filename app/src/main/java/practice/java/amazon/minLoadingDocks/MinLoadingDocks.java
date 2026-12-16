package practice.java.amazon.minLoadingDocks;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MinLoadingDocks {

    public int minLoadingDocks(int[][] intervals) {
        if (intervals == null || intervals.length == 0)
            return 0;

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int numDocks = 0;

        for (int i = 0; i < intervals.length; i++) {
            int startCurr = intervals[i][0];
            int endCurr = intervals[i][1];

            // Free docks occupied by trucks that have departed
            while (!minHeap.isEmpty() && minHeap.peek() <= startCurr) {
                minHeap.poll();
            }

            // Assign a dock to the arriving truck
            minHeap.offer(endCurr);

            // Track the maximum number of simultaneously occupied docks
            numDocks = Math.max(numDocks, minHeap.size());
        }

        return numDocks;
    }
}

/*
 *
 * int[][] intervals = {
 * {1, 4},
 * {2, 5},
 * {4, 6},
 * {7, 9}
 * };
 *
 *
 */
