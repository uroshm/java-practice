package practice.java.amazon.rackMilestoneEventProcessor.exceptions;

public class DuplicateRackEventException extends RuntimeException {
    public DuplicateRackEventException(String message) {
        super(message);
    }
}
