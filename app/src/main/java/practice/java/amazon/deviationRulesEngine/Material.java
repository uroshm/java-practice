package practice.java.amazon.deviationRulesEngine;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class Material {
    private final String materialId;
    private final Integer requiredQuantity;
    private final Integer availableQuantity;
}
