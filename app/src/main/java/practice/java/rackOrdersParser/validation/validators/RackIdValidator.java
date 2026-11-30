package practice.java.rackOrdersParser.validation.validators;

import java.util.ArrayList;
import java.util.List;

import practice.java.rackOrdersParser.validation.ValidationResult;
import practice.java.rackOrdersParser.validation.ValidatorName;
import practice.java.rackOrdersParser.validation.inputs.RackIdInput;

public class RackIdValidator implements Validator<RackIdInput> {

    @Override
    public ValidationResult validate(RackIdInput rackIdInput) {
        List<String> messages = new ArrayList<>();
        boolean isValid = true;
        String rackId = rackIdInput.rackId();
        if (rackId == null || rackId.isBlank()) {
            isValid = false;
            messages.add("Rack ID is required and must not be blank.");
        }
        if (!rackIdInput.isUnique()) {
            isValid = false;
            messages.add("rackId passed in was not unique.");
        }

        return new ValidationResult(isValid, List.copyOf(messages));
    }

    @Override
    public ValidatorName getValidationName() {
        return ValidatorName.RACK_ID;
    }

    // * rack_id Required, nonblank, and unique within the CSV file
}
