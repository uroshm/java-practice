package practice.java.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequent {

    /**
     * Returns the k most frequent elements in nums, in any order.
     * The answer is guaranteed to be unique.
     */

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countByValue = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            countByValue.put(nums[i], countByValue.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> q = new PriorityQueue<>((a, b) -> Integer.compare(k, k));
        for (var entry : countByValue.entrySet()) {
            q.add(entry.getKey());
        }

        int[] answer = new int[k];
        for (int j = 0; j < k; j++) {
            answer[j] = q.poll();
        }
        return answer;
    }

    public static void main(String[] args) {
        TopKFrequent solution = new TopKFrequent();
        int[] nums = { 1, 1, 1, 2, 2, 3 };
        int k = 2;

        System.out.println(Arrays.toString(solution.topKFrequent(nums, k)));
        // Expected: [1, 2] in either order.
    }
}
