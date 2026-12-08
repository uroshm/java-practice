package practice.java.amazon.rackLifecycleTrackerV2.Events;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.Getter;
import practice.java.amazon.rackLifecycleTrackerV2.Transition;

public class ListenerImpl implements Listener<Transition> {

    @Getter
    private final String id;

    private List<Transition> transitions = new ArrayList<>();

    public List<Transition> getTransitions() {
        return List.copyOf(transitions);
    }

    public ListenerImpl(String id) {
        this.id = id;
    }

    @Override
    public boolean consume(Transition message) {
        validateMessage(message);
        return transitions.add(message);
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
