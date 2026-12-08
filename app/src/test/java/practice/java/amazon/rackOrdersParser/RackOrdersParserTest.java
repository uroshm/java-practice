package practice.java.amazon.rackOrdersParser;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import practice.java.amazon.rackOrdersParser.validation.inputs.RackIdInput;
import practice.java.amazon.rackOrdersParser.validation.validators.RackIdValidator;
import practice.java.amazon.rackOrdersParser.validation.validators.VendorNameValidator;

public class RackOrdersParserTest {

    private final RackIdValidator rackIdValidator = new RackIdValidator();
    private final VendorNameValidator vendorNameValidator = new VendorNameValidator();

    @Test
    void readsMockCsvWithoutThrowing() throws URISyntaxException {
        var resource = getClass().getResource("/rack_orders_mock.csv");
        assertNotNull(resource, "rack_orders_mock.csv must be available on the test classpath");

        Path csvPath = Path.of(resource.toURI());
        var parser = new RackOrdersParser();

        assertDoesNotThrow(() -> parser.readCsv(csvPath));
    }

    @Test
    void reportsWrongFieldCountsByFileLine(@TempDir Path tempDir) throws IOException {
        Path csv = Files.writeString(
                tempDir.resolve("orders.csv"),
                """
                        rack_id,vendor_name,quantity,order_date,expected_delivery_date
                        RACK-1001,Acme,2,2026-11-01
                        RACK-1002,Acme,2,2026-11-01,2026-11-02,extra
                        RACK-1003,"Vector, Inc.",2,2026-11-01,2026-11-02
                        """);

        var result = new RackOrdersParser().readCsv(csv);
        var errors = result.getErrorsByRecord();

        assertEquals(Set.of(2L, 3L), errors.keySet());
        for (var error : errors.values()) {
            assertFalse(error.isValid());
            assertFalse(error.message().isEmpty());
        }
        assertEquals(
                List.of(new RackOrder("RACK-1003", "Vector, Inc.", "2", "2026-11-01", "2026-11-02")),
                result.getRackOrders());
    }

    @Test
    void reportsBothErrorsAndAcceptsOnlyTheNextRow(@TempDir Path tempDir) throws IOException {
        Path csv = Files.writeString(
                tempDir.resolve("orders.csv"),
                """
                        rack_id,vendor_name,quantity,order_date,expected_delivery_date
                        ,Acme,ten,2026-11-01,2026-11-02
                        RACK-1001,Acme,2,2026-11-01,2026-11-02
                        """);
        var parser = new RackOrdersParser();

        var parseResult = parser.readCsv(csv);

        var orders = parseResult.getRackOrders();
        var errors = parseResult.getErrorsByRecord();
        assertEquals(Set.of(2L), errors.keySet());
        var result = errors.get(2L);

        assertAll(
                () -> assertFalse(result.isValid()),
                () -> assertTrue(
                        result.message().stream()
                                .anyMatch(message -> message.contains("blank")),
                        "Expected a blank rack ID error"),
                () -> assertTrue(
                        result.message().stream()
                                .anyMatch(message -> message.contains("integer")),
                        "Expected an invalid quantity error"),
                () -> assertEquals(
                        List.of("RACK-1001"),
                        orders.stream().map(RackOrder::rackId).toList()));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = { " ", "  ", "\t" })
    void rejectsMissingOrBlankRackId(String rackId) {
        var result = rackIdValidator.validate(new RackIdInput(rackId, true));

        assertFalse(result.isValid());
        assertTrue(result.message().stream().anyMatch(message -> message.contains("blank")));
    }

    @Test
    void acceptsUniqueRackId() {
        var result = rackIdValidator.validate(new RackIdInput("RACK-1001", true));

        assertTrue(result.isValid());
        assertTrue(result.message().isEmpty());
    }

    @Test
    void rejectsDuplicateRackId() {
        var result = rackIdValidator.validate(new RackIdInput("RACK-1001", false));

        assertFalse(result.isValid());
        assertTrue(result.message().stream().anyMatch(message -> message.contains("not unique")));
    }

    @Test
    void onlyAcceptedRowsReserveRackIds(@TempDir Path tempDir) throws IOException {
        Path csv = Files.writeString(
                tempDir.resolve("orders.csv"),
                """
                        rack_id,vendor_name,quantity,order_date,expected_delivery_date
                        RACK-1001,Acme,ten,2026-11-01,2026-11-02
                        RACK-1001,Acme,2,2026-11-01,2026-11-02
                        RACK-1001,Acme,3,2026-11-01,2026-11-02
                        """);
        var parser = new RackOrdersParser();

        var parseResult = parser.readCsv(csv);
        var errorsByLine = parseResult.getErrorsByRecord();
        assertEquals(Set.of(2L, 4L), errorsByLine.keySet());

        assertAll(
                () -> assertEquals(
                        List.of(new RackOrder("RACK-1001", "Acme", "2", "2026-11-01",
                                "2026-11-02")),
                        parseResult.getRackOrders()),
                () -> assertTrue(
                        errorsByLine.get(2L).message().stream()
                                .anyMatch(message -> message.contains("integer")),
                        "Line 2 should fail quantity validation"),
                () -> assertTrue(
                        errorsByLine.get(4L).message().stream()
                                .anyMatch(message -> message.contains("not unique")),
                        "Line 4 should fail duplicate validation"));
    }

    @Test
    void vendorValidationTest(@TempDir Path tempDir) throws IOException {
        Path csv = Files.writeString(
                tempDir.resolve("orders.csv"),
                """
                        rack_id,vendor_name,quantity,order_date,expected_delivery_date
                        RACK-1001,,ten,2026-11-01,2026-11-02
                        """);
        var parser = new RackOrdersParser();

        var result = parser.readCsv(csv);

        assertTrue(result.getRackOrders().isEmpty());
        assertEquals(Set.of(2L), result.getErrorsByRecord().keySet());
    }

    @Test
    void keepsResultsAndRackIdsSeparateBetweenReads(@TempDir Path tempDir) throws IOException {
        Path firstCsv = Files.writeString(
                tempDir.resolve("first.csv"),
                """
                        rack_id,vendor_name,quantity,order_date,expected_delivery_date
                        RACK-1001,Acme,2,2026-11-01,2026-11-02
                        RACK-1002,Acme,ten,2026-11-01,2026-11-02
                        """);
        Path secondCsv = Files.writeString(
                tempDir.resolve("second.csv"),
                """
                        rack_id,vendor_name,quantity,order_date,expected_delivery_date
                        RACK-1001,Acme,3,2026-11-01,2026-11-02
                        """);
        var parser = new RackOrdersParser();

        var first = parser.readCsv(firstCsv);
        var second = parser.readCsv(secondCsv);

        assertAll(
                () -> assertEquals(
                        List.of(new RackOrder("RACK-1001", "Acme", "2", "2026-11-01", "2026-11-02")),
                        first.getRackOrders()),
                () -> assertEquals(Set.of(3L), first.getErrorsByRecord().keySet()),
                () -> assertEquals(
                        List.of(new RackOrder("RACK-1001", "Acme", "3", "2026-11-01", "2026-11-02")),
                        second.getRackOrders()),
                () -> assertTrue(second.getErrorsByRecord().isEmpty()));
    }
}
