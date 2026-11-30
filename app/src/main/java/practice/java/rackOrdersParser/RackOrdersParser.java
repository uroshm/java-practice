package practice.java.rackOrdersParser;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import practice.java.rackOrdersParser.validation.ValidationResult;
import practice.java.rackOrdersParser.validation.inputs.RackIdInput;
import practice.java.rackOrdersParser.validation.validators.QuantityValidator;
import practice.java.rackOrdersParser.validation.validators.RackIdValidator;
import practice.java.rackOrdersParser.validation.validators.Validator;

public class RackOrdersParser {

    private final Validator<RackIdInput> rackIdValidator = new RackIdValidator();
    private final Validator<String> quantityValidator = new QuantityValidator();

    private List<RackOrder> orders = new ArrayList<>();

    private Set<String> rackIds = new HashSet<>(); // used purely for uniqueness checking

    private Map<CSVRecord, ValidationResult> results = new HashMap<>();

    public void readCsv(Path filePath) throws IOException {
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();

        try (Reader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8);
                CSVParser parser = format.parse(reader)) {

            for (CSVRecord record : parser) {

                System.out.println("Record: " + record.getRecordNumber());
                validateRow(record);
                // TODO: Validate the row
                // TODO: Record validation errors
                // TODO: Create a RackOrder if valid
            }
        }
    }

    private void validateRow(CSVRecord record) {
        String rackId = record.get("rack_id");
        String vendor = record.get("vendor_name");
        String quantity = record.get("quantity");
        String orderDate = record.get("order_date");
        String deliveryDate = record.get("expected_delivery_date");

        var rackIdValidationResult = getRackIdResult(record, rackId, vendor, quantity, orderDate, deliveryDate);
        var quantityValidationResult = getQuantityResult(record, rackId, vendor, quantity, orderDate, deliveryDate);

        if (rackIdValidationResult.isValid() && quantityValidationResult.isValid()) {
            orders.add(
                    new RackOrder(
                            rackId, vendor, quantity, orderDate, deliveryDate));
        } else {
            var resultEntry = results.getOrDefault(record, new ValidationResult(false, new ArrayList<String>()));
            if (resultEntry != null) {
                if (!rackIdValidationResult.isValid())
                    resultEntry.message().addAll(rackIdValidationResult.message());
                if (!quantityValidationResult.isValid())
                    resultEntry.message().addAll(quantityValidationResult.message());
                results.put(record, resultEntry);
            }

        }

    }

    private ValidationResult getRackIdResult(CSVRecord record, String rackId, String vendor, String quantity,
            String orderDate,
            String deliveryDate) {
        var rackIdResult = rackIdValidator.validate(
                new RackIdInput(rackId, rackIds.contains(rackId) ? false : true));
        if (rackIdResult.isValid())
            rackIds.add(rackId);

        return rackIdResult;
    }

    private ValidationResult getQuantityResult(CSVRecord record, String rackId, String vendor, String quantity,
            String orderDate,
            String deliveryDate) {
        var quantityResult = quantityValidator.validate(
                quantity);
        return quantityResult;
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
