package practice.java.amazon.shipmentStream;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;

class ShipmentStreamTest {

    @Test
    void test1() {
        ShipmentStream stream = new ShipmentStream();

        System.out.println(stream.getCurrentStatus("UNKNOWN"));
    }

    @Test
    void test2() {
        ShipmentStream stream = new ShipmentStream();

        stream.processEvent(
                new Event("abc123", Status.SHIPPED, LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 10, 0))));
        stream.processEvent(
                new Event("abc123", Status.PACKED, LocalDateTime.of(LocalDate.now(), LocalTime.of(10, 5, 0))));
    }
}
