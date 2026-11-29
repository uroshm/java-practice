package practice.java.rackOrdersParser.validation;

public interface Validator<I> {
    ValidatorName getValidationName();

    ValidationResult validate(I input);
}
