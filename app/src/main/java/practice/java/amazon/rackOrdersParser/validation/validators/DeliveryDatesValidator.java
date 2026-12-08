package practice.java.amazon.rackOrdersParser.validation.validators;

import java.time.LocalDate;
import java.time.chrono.IsoEra;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import practice.java.amazon.rackOrdersParser.validation.ValidationResult;
import practice.java.amazon.rackOrdersParser.validation.ValidatorName;
import practice.java.amazon.rackOrdersParser.validation.inputs.DeliveryDates;

public class DeliveryDatesValidator implements Validator<DeliveryDates> {

    private static final DateTimeFormatter DATE_FORMAT = new DateTimeFormatterBuilder()
            .appendValue(ChronoField.YEAR_OF_ERA, 4)
            .appendPattern("-MM-dd")
            .parseDefaulting(ChronoField.ERA, IsoEra.CE.getValue())
            .toFormatter(Locale.ROOT)
            .withResolverStyle(ResolverStyle.STRICT);

    @Override
    public ValidatorName getValidationName() {
        return ValidatorName.DELIVERY_DATES;
    }

    @Override
    public ValidationResult validate(DeliveryDates input) {
        List<String> messages = new ArrayList<>();

        var orderParsed = parseDate(input.orderDate(), "order_date", messages);
        var deliveryParsed = parseDate(input.deliveryDate(), "expected_delivery_date", messages);

        if (orderParsed != null && deliveryParsed != null && deliveryParsed.isBefore(orderParsed)) {
            messages.add("Delivery date must be on or after order date.");
        }
        return new ValidationResult(messages.isEmpty(), List.copyOf(messages));
    }

    private LocalDate parseDate(String value, String field, List<String> messages) {
        if (value == null || value.isBlank()) {
            messages.add(field + " is required.");
            return null;
        }
        try {
            return LocalDate.parse(value, DATE_FORMAT);
        } catch (DateTimeParseException ex) {
            messages.add(field + " must be a valid date in yyyy-MM-dd format.");
            return null;
        }
    }
}
