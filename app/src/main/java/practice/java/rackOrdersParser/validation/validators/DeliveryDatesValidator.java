package practice.java.rackOrdersParser.validation.validators;

import practice.java.rackOrdersParser.validation.ValidationResult;
import practice.java.rackOrdersParser.validation.ValidatorName;
import practice.java.rackOrdersParser.validation.inputs.DeliveryDates;

public class DeliveryDatesValidator implements Validator<DeliveryDates> {

    @Override
    public ValidatorName getValidationName() {
        return ValidatorName.DELIVERY_DATES;
    }

    @Override
    public ValidationResult validate(DeliveryDates input) {
        // TODO: not implemented
        return null;
    }
}
