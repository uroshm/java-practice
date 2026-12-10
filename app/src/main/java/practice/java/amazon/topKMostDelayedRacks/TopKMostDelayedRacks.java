package practice.java.amazon.topKMostDelayedRacks;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class TopKMostDelayedRacks {
    public record Rack(
            String rackId,
            int plannedLanding,
            int actualLanding) {
        public int getDelay() {
            return (int) actualLanding - plannedLanding;
        }
    }

    public static List<String> topK(Rack[] racks, int k) {
        PriorityQueue<Rack> queue = new PriorityQueue<Rack>(Comparator.comparingInt(r -> r.getDelay()));
        for (int i = 0; i < racks.length; i++) {
            queue.add(racks[i]);
            if (queue.size() > k) {
                queue.poll();
            }
        }
        return queue.stream().map(r -> r.rackId()).toList();
    }
}

/*
 * racks = [
 * ("A", 10, 15),
 * ("B", 20, 22),
 * ("C", 10, 18),
 * ("D", 30, 29),
 * ("E", 40, 46)
 * ]
 *
 * k = 3
 *
 * Output: ["C", "E", "A"]
 */
