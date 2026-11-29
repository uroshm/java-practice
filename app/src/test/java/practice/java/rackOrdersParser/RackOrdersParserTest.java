package practice.java.rackOrdersParser;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.net.URISyntaxException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

public class RackOrdersParserTest {

    @Test
    void readsMockCsvWithoutThrowing() throws URISyntaxException {
        var resource = getClass().getResource("/rack_orders_mock.csv");
        assertNotNull(resource, "rack_orders_mock.csv must be available on the test classpath");

        Path csvPath = Path.of(resource.toURI());
        var parser = new RackOrdersParser();

        assertDoesNotThrow(() -> parser.readCsv(csvPath));
    }

    @Test
    void testRackValidation() {
    }
}
