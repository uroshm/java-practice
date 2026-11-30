package practice.java.rackOrdersParser;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.apache.commons.csv.CSVRecord;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.test.util.ReflectionTestUtils;
import practice.java.rackOrdersParser.validation.ValidationResult;
import practice.java.rackOrdersParser.validation.inputs.RackIdInput;
import practice.java.rackOrdersParser.validation.validators.RackIdValidator;

public class RackOrdersParserTest {

    private final RackIdValidator rackIdValidator = new RackIdValidator();

    @Test
    void readsMockCsvWithoutThrowing() throws URISyntaxException {
        var resource = getClass().getResource("/rack_orders_mock.csv");
        assertNotNull(resource, "rack_orders_mock.csv must be available on the test classpath");

        Path csvPath = Path.of(resource.toURI());
        var parser = new RackOrdersParser();

        assertDoesNotThrow(() -> parser.readCsv(csvPath));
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

        parser.readCsv(csv);

        List<?> orders = assertInstanceOf(
                List.class, ReflectionTestUtils.getField(parser, "orders"));
        Map<?, ?> errors = assertInstanceOf(
                Map.class, ReflectionTestUtils.getField(parser, "results"));
        assertEquals(1, errors.size());
        var rejectedRow = errors.entrySet().iterator().next();
        var record = assertInstanceOf(CSVRecord.class, rejectedRow.getKey());
        var result = assertInstanceOf(ValidationResult.class, rejectedRow.getValue());

        assertAll(
                () -> assertEquals("", record.get("rack_id")),
                () -> assertFalse(result.isValid()),
                () -> assertTrue(
                        result.message().stream().anyMatch(message -> message.contains("blank")),
                        "Expected a blank rack ID error"),
                () -> assertTrue(
                        result.message().stream().anyMatch(message -> message.contains("integer")),
                        "Expected an invalid quantity error"),
                () -> assertEquals(
                        List.of("RACK-1001"),
                        orders.stream().map(RackOrder.class::cast).map(RackOrder::rackId).toList()));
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
}
