package practice.java.amazon.rackOrdersParser.validation.validators;

import java.util.ArrayList;
import java.util.List;

import practice.java.amazon.rackOrdersParser.validation.ValidationResult;
import practice.java.amazon.rackOrdersParser.validation.ValidatorName;

public class QuantityValidator implements Validator<String> {

    @Override
    public ValidatorName getValidationName() {
        return ValidatorName.QUANTITY;
    }

    @Override
    public ValidationResult validate(String input) {
        List<String> messages = new ArrayList<>();
        boolean isValid = true;
        if (input == null) {
            isValid = false;
            messages.add("You passed in a null quantity.");
        }

        else {
            try {
                Integer quantity = Integer.valueOf(input);
                var isInteger = quantity instanceof Integer;

                if (!isInteger) {
                    isValid = false;
                    messages.add("Quantity of " + input + " is invalid, needs to be an integer.");
                }
                var isPositiveInteger = isInteger ? Integer.valueOf(input) > 0 : false;
                if (!isPositiveInteger) {
                    isValid = false;
                    messages.add("Quantity of " + input + " needs to be positive.");
                }
            } catch (Exception ex) {
                isValid = false;
                messages.add("Quantity of " + input + " is invalid, needs to be an integer.");
            }
        }

        return new ValidationResult(isValid, List.copyOf(messages));
    }
}
