package practice.java.amazon.rackOrdersParser.validation;

import java.util.List;

public record ValidationResult(boolean isValid, List<String> message) {
}
