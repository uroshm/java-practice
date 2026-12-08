package practice.java.amazon.rackOrdersParser;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import practice.java.amazon.rackOrdersParser.validation.validators.QuantityValidator;

class QuantityValidatorTest {

    private final QuantityValidator validator = new QuantityValidator();

    @Test
    void acceptsPositiveInteger() {
        var result = validator.validate("1");

        assertTrue(result.isValid());
        assertTrue(result.message().isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = { "0", "-1" })
    void rejectsNonPositiveIntegers(String quantity) {
        var result = validator.validate(quantity);

        assertFalse(result.isValid());
        assertTrue(result.message().stream().anyMatch(message -> message.contains("positive")));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = { "ten", "1.5", "2147483648" })
    void reportsAnErrorForUnparseableOrMissingQuantities(String quantity) {
        var result = validator.validate(quantity);

        assertFalse(result.isValid());
        assertFalse(result.message().isEmpty());
    }
}
