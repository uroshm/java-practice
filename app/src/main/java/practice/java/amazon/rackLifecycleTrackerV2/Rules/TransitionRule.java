package practice.java.amazon.rackLifecycleTrackerV2.Rules;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import practice.java.amazon.rackLifecycleTrackerV2.Rack;
import practice.java.amazon.rackLifecycleTrackerV2.Status;

public class TransitionRule implements Rule<Rack, Status> {

    Map<Status, List<Status>> validEndStatusByStartStatus = new HashMap<>();

    public TransitionRule() {
        validEndStatusByStartStatus.put(
                Status.PLANNED, List.of(Status.MATERIAL_ORDERED, Status.ON_HOLD));
        validEndStatusByStartStatus.put(
                Status.MATERIAL_ORDERED, List.of(Status.BUILT, Status.ON_HOLD));
        validEndStatusByStartStatus.put(Status.BUILT, List.of(Status.SHIPPED, Status.ON_HOLD));
        validEndStatusByStartStatus.put(Status.SHIPPED, List.of(Status.LANDED, Status.ON_HOLD));
        validEndStatusByStartStatus.put(Status.LANDED, List.of(Status.LIVE, Status.ON_HOLD));
        validEndStatusByStartStatus.put(Status.LIVE, Collections.emptyList());
    }

    @Override
    public boolean isValid(Rack rack, Status endStatus) {
        Objects.requireNonNull(rack.getCurrentStatus());
        Objects.requireNonNull(endStatus);

        Status currentStatus = rack.getCurrentStatus();
        if (currentStatus == Status.ON_HOLD)
            return isOnHoldTransitionValid(rack, endStatus);
        else
            return validEndStatusByStartStatus
                    .getOrDefault(rack.getCurrentStatus(), null)
                    .contains(endStatus);
    }

    private boolean isOnHoldTransitionValid(Rack rack, Status outputState) {
        Status preHoldStatus = rack.getPreHoldStatus();
        if (preHoldStatus != null && outputState == preHoldStatus)
            return true;
        else
            return false;
    }
}
