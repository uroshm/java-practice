package practice.java.amazon.rackOrdersParser;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.Getter;
import practice.java.amazon.rackOrdersParser.validation.ValidationResult;

public class ParseResult {

    @Getter
    String fileName;

    @Getter
    private Map<Long, ValidationResult> errorsByRecord = new HashMap<>();

    @Getter
    private List<RackOrder> rackOrders = new ArrayList<>();

    public ParseResult(String fileName, Map<Long, ValidationResult> errorsByRecord, List<RackOrder> rackOrders) {
        this.fileName = fileName;
        this.errorsByRecord = errorsByRecord;
        this.rackOrders = rackOrders;
    }
}
