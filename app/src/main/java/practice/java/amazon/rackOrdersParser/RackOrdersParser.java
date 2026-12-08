package practice.java.amazon.rackOrdersParser;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import practice.java.amazon.rackOrdersParser.validation.ValidationResult;
import practice.java.amazon.rackOrdersParser.validation.inputs.DeliveryDates;
import practice.java.amazon.rackOrdersParser.validation.inputs.RackIdInput;
import practice.java.amazon.rackOrdersParser.validation.validators.DeliveryDatesValidator;
import practice.java.amazon.rackOrdersParser.validation.validators.QuantityValidator;
import practice.java.amazon.rackOrdersParser.validation.validators.RackIdValidator;
import practice.java.amazon.rackOrdersParser.validation.validators.Validator;
import practice.java.amazon.rackOrdersParser.validation.validators.VendorNameValidator;

public class RackOrdersParser {
    private static final int REQUIRED_COLUMN_COUNT = 5;

    private final Validator<RackIdInput> rackIdValidator = new RackIdValidator();
    private final Validator<String> quantityValidator = new QuantityValidator();
    private final Validator<String> vendorNameValidator = new VendorNameValidator();
    private final Validator<DeliveryDates> datesValidator = new DeliveryDatesValidator();

    public ParseResult readCsv(Path filePath) throws IOException {
        var parseResult = new ParseResult(filePath.toString(), new HashMap<>(), new ArrayList<>());
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        Set<String> rackIds = new HashSet<>(); // used purely for uniqueness checking

        try (Reader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8);
                CSVParser parser = format.parse(reader)) {
            for (CSVRecord record : parser) {
                System.out.println("record " + record);
                if (record.size() != REQUIRED_COLUMN_COUNT) {
                    var resultEntry = parseResult.getErrorsByRecord().getOrDefault(record,
                            new ValidationResult(false, new ArrayList<String>()));
                    resultEntry.message()
                            .add("You must have " + REQUIRED_COLUMN_COUNT + " properly populated in the CSV.");
                    parseResult.getErrorsByRecord().put(record.getRecordNumber() + 1, resultEntry);
                    continue;
                }
                validateRow(record, rackIds, parseResult);
            }
        }
        return parseResult;
    }

    private void validateRow(CSVRecord record, Set<String> rackIds, ParseResult parseResult) {
        String rackId = record.get("rack_id");
        String vendor = record.get("vendor_name");
        String quantity = record.get("quantity");
        String orderDate = record.get("order_date");
        String deliveryDate = record.get("expected_delivery_date");

        var rackIdValidationResult = rackIdValidator
                .validate(new RackIdInput(rackId, rackIds.contains(rackId) ? false : true));
        var quantityValidationResult = quantityValidator.validate(quantity);
        var vendorNameValidationResult = vendorNameValidator.validate(vendor);
        var datesValidationResult = datesValidator.validate(new DeliveryDates(orderDate, deliveryDate));

        if (allValidationsPassed(rackIdValidationResult, quantityValidationResult, vendorNameValidationResult,
                datesValidationResult)) {
            parseResult.getRackOrders().add(
                    new RackOrder(
                            rackId, vendor, quantity, orderDate, deliveryDate));
            rackIds.add(rackId);
        } else {
            var resultEntry = parseResult.getErrorsByRecord().getOrDefault(record,
                    new ValidationResult(false, new ArrayList<String>()));
            if (resultEntry != null) {
                if (!rackIdValidationResult.isValid())
                    resultEntry.message().addAll(rackIdValidationResult.message());
                if (!quantityValidationResult.isValid())
                    resultEntry.message().addAll(quantityValidationResult.message());
                if (!vendorNameValidationResult.isValid())
                    resultEntry.message().addAll(vendorNameValidationResult.message());
                if (!datesValidationResult.isValid())
                    resultEntry.message().addAll(datesValidationResult.message());
                parseResult.getErrorsByRecord().put(record.getRecordNumber() + 1, resultEntry);
            }
        }
    }

    private boolean allValidationsPassed(ValidationResult rackIdValidationResult,
            ValidationResult quantityValidationResult, ValidationResult vendorNameValidationResult,
            ValidationResult datesValidationResult) {
        return rackIdValidationResult.isValid() && quantityValidationResult.isValid()
                && vendorNameValidationResult.isValid() && datesValidationResult.isValid();
    }
}

/*
 * Our vendors send us CSV files containing rack orders. We need to process
 * these files, validate the incoming orders, and identify records that contain
 * invalid data.
 *
 * Your task is to design and implement a CSV Rack Orders Parser in Java.
 *
 * The parser should read a CSV file containing rack orders, validate each
 * record against our business requirements, and produce a result identifying
 * valid orders and invalid rows.
 *
 * CSV validation requirements
 * Column Validation rule
 * rack_id Required, nonblank, and unique within the CSV file
 * vendor_name Required and nonblank
 * quantity Must be a valid integer greater than zero
 * order_date Required, valid date in yyyy-MM-dd format
 * expected_delivery_date Required, valid date in yyyy-MM-dd format, and cannot
 * precede order_date
 *
 * Additional requirements
 * 1. Each data row must contain exactly five fields.
 * 2. Standard CSV quoting must be supported. For example, "Vector, Inc." is one
 * field, not two.
 * 3. If a row contains multiple validation errors, report all applicable errors
 * for that row.
 * 4. An invalid row should not prevent the parser from processing subsequent
 * rows.
 * 5. Whitespace around unquoted field values may be trimmed before validation.
 * Expected output
 * Your parser should produce two collections: valid rack orders and validation
 * errors.
 *
 * A few important details:
 * - setHeader() reads column names from the first row.
 * - setSkipHeaderRecord(true) ensures the header isn't treated as an order.
 * - record.get("rack_id") accesses a field by its column name.
 * - record.getRecordNumber() gives the CSV record number.
 * - try-with-resources closes the file and parser automatically.
 * - This reads records one at a time rather than loading the entire file into
 * memory.
 * Important: The snippet assumes a record contains all the named fields. Your
 * final implementation must handle missing columns or fields without
 * unexpectedly stopping the entire import. Also, CSV record numbers are not
 * always physical file line numbers if quoted fields contain newlines.
 *
 */
