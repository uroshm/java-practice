package practice.java.amazon.rackOrdersParser.validation.validators;

import practice.java.amazon.rackOrdersParser.validation.ValidationResult;
import practice.java.amazon.rackOrdersParser.validation.ValidatorName;

public interface Validator<T> {
    ValidatorName getValidationName();

    ValidationResult validate(T input);
}
