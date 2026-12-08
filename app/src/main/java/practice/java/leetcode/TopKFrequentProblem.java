package practice.java.leetcode;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;

public class TopKFrequentProblem {

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        var sorted = map.entrySet().stream().sorted(Map.Entry.comparingByValue(Collections.reverseOrder())).toList();

        int[] solution = new int[k];
        for (int i = 0; i < k; i++) {
            solution[i] = (int) sorted.get(i).getKey();
        }
        return solution;
    }

    public int[] topKFrequentOptimized(int[] nums, int k) {
        Map<Integer, Integer> freqByValue = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            freqByValue.put(nums[i], freqByValue.getOrDefault(nums[i], 0) + 1);
        }
        PriorityQueue<Entry<Integer, Integer>> queue = new PriorityQueue<>(Map.Entry.comparingByValue());
        for (var entry : freqByValue.entrySet()) {
            queue.add(entry);
            if (queue.size() > k) {
                queue.poll();
            }
        }

        return queue.stream().mapToInt(Map.Entry::getKey).toArray();
    }
}

/*
 *
 * nums = new int[]{1, 1, 1, 2, 2, 3};
 * k = 2;
 *
 * // Expected: [1, 2]
 */
