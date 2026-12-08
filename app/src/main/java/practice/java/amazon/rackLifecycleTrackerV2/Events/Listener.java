package practice.java.amazon.rackLifecycleTrackerV2.Events;

public interface Listener<T> {
    public boolean consume(T message);
}
