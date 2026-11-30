package practice.java.rackOrdersParser.validation.validators;

import practice.java.rackOrdersParser.validation.ValidationResult;
import practice.java.rackOrdersParser.validation.ValidatorName;

public interface Validator<T> {
    ValidatorName getValidationName();

    ValidationResult validate(T input);
}
