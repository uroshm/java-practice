package practice.java.rackOrdersParser;

public record RackOrder(
        String rackId,
        String vendorName,
        String quantity,
        String orderDate,
        String expectedDeliveryDate) {
}
