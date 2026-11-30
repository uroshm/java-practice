package practice.java.rackOrdersParser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.csv.CSVRecord;

import lombok.Getter;
import practice.java.rackOrdersParser.validation.ValidationResult;

public class ParseResult {

    @Getter
    String fileName;

    @Getter
    private Map<CSVRecord, ValidationResult> errorsByRecord = new HashMap<>();

    @Getter
    private List<RackOrder> rackOrders = new ArrayList<>();

    public ParseResult(String fileName, Map<CSVRecord, ValidationResult> errorsByRecord, List<RackOrder> rackOrders) {
        this.fileName = fileName;
        this.errorsByRecord = errorsByRecord;
        this.rackOrders = rackOrders;
    }
}
