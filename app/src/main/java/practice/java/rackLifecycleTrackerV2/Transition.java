package practice.java.rackLifecycleTrackerV2;

import java.time.LocalDateTime;

public record Transition(
        String rackId, Status startStatus, Status endStatus, LocalDateTime timestamp) {
}
