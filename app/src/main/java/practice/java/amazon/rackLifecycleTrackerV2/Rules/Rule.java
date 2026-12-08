package practice.java.amazon.rackLifecycleTrackerV2.Rules;

public interface Rule<I, O> {
    boolean isValid(I input, O output);
}
