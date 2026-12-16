package practice.java.amazon.shipmentStream;

import java.time.LocalDateTime;
import java.util.Objects;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class Event {

    @Getter
    private final String shipmentId;

    @Getter
    private final Status status;

    @Getter
    private final LocalDateTime timestamp;

    @Override
    public boolean equals(Object other) {
        if (this == other)
            return true;
        if (!(other instanceof Event event)) {
            return false;
        }
        return shipmentId.equals(event.getShipmentId()) && status == event.getStatus()
                && timestamp.equals(event.getTimestamp());
    }

    @Override
    public int hashCode() {
        return Objects.hash(shipmentId, status, timestamp);
    }
}
