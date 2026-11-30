package practice.java.rackOrdersParser.validation.validators;

import practice.java.rackOrdersParser.validation.ValidationResult;
import practice.java.rackOrdersParser.validation.ValidatorName;

public interface Validator<I> {
    ValidatorName getValidationName();

    ValidationResult validate(I input);
}
