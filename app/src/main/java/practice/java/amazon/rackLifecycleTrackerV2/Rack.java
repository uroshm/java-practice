package practice.java.amazon.rackLifecycleTrackerV2;

import lombok.Getter;
import lombok.Setter;

public class Rack {

    @Getter
    private String rackId;

    @Getter
    @Setter
    private Status currentStatus;
    @Getter
    @Setter
    private Status preHoldStatus;

    public Rack(String rackId) {
        this.rackId = rackId;
        this.currentStatus = Status.PLANNED;
    }
}
