package practice.java.rackLifecycleTrackerV2.Events;

public interface Listener<T> {
    public boolean consume(T message);
}
