package practice.java.amazon.rackOrdersParser.validation.validators;

import java.util.ArrayList;
import java.util.List;

import practice.java.amazon.rackOrdersParser.validation.ValidationResult;
import practice.java.amazon.rackOrdersParser.validation.ValidatorName;

public class VendorNameValidator implements Validator<String> {

    @Override
    public ValidatorName getValidationName() {
        return ValidatorName.VENDOR_NAME;
    }

    @Override
    public ValidationResult validate(String input) {
        List<String> messages = new ArrayList<>();
        boolean isValid = true;

        if (input == null) {
            isValid = false;
            messages.add("Vendor name must not be null.");
        }
        if (input.isBlank()) {
            isValid = false;
            messages.add("Vendor name must not be blank.");
        }
        return new ValidationResult(isValid, List.copyOf(messages));
    }

}
