package practice.java.amazon.topKMostDelayedRacks;

import java.util.List;

public class TopKMostDelayedRacks {
    public record Rack(String rackId, int plannedLanding, int actualLanding) {
        public long delay() {
            return (long) actualLanding - plannedLanding;
        }
    }

    public static List<String> topK(Rack[] racks, int k) {
        return null;
    }
}
