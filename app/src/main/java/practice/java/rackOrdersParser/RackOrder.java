package practice.java.rackOrdersParser;

import java.time.LocalDate;

public record RackOrder(
        String rackId,
        String vendorName,
        int quantity,
        LocalDate orderDate,
        LocalDate expectedDeliveryDate) {
}
