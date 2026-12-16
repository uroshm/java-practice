package practice.java.amazon.shipmentStream;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ShipmentStream {

    Map<String, Event> eventByShipmentId = new HashMap<>();
    // PriorityQueue<Event> q = new PriorityQueue<>(
    // Comparator.comparing(Event::getTimestamp).reversed());

    // Called whenever a new shipment event arrives
    public void processEvent(Event event) {
        var existingEvent = eventByShipmentId.getOrDefault(event.getShipmentId(), null);
        if (existingEvent == null) {
            eventByShipmentId.put(event.getShipmentId(), event);
        } else {
            if (existingEvent.getTimestamp().isBefore(event.getTimestamp())) {
                eventByShipmentId.put(event.getShipmentId(), event);
            }
        }
        // q.offer(event);
        System.out.println("Done");
    }

    // Returns the latest known status for a shipment
    public Optional<Status> getCurrentStatus(String shipmentId) {
        var event = eventByShipmentId.get(shipmentId);

        if (event != null)
            return Optional.of(event.getStatus());
        else
            return Optional.empty();
    }

    // id1
    // event123 10AM
    // evnt32 11AM
    // id2

}
