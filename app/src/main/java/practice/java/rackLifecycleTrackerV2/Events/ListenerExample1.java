package practice.java.rackLifecycleTrackerV2.Events;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import practice.java.rackLifecycleTrackerV2.Transition;

public class ListenerExample1 implements Listener<Transition> {

    private List<Transition> transitions = new ArrayList<>();

    @Override
    public boolean consume(Transition message) {
        validateMessage(message);
        transitions.add(message);

        return true;
    }

    private void validateMessage(Transition message) {
        Objects.requireNonNull(message);
        Objects.requireNonNull(message.rackId());
        Objects.requireNonNull(message.startStatus());
        Objects.requireNonNull(message.endStatus());
        Objects.requireNonNull(message.endStatus());
        Objects.requireNonNull(message.timestamp());
    }
}
