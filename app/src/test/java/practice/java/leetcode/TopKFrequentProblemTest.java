package practice.java.leetcode;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

public class TopKFrequentProblemTest {

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void returnsTwoMostFrequentElements(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { 1, 2 }, new int[] { 1, 1, 1, 2, 2, 3 }, 2);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void handlesSingleElement(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { 7 }, new int[] { 7 }, 1);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void returnsOneValueWhenEveryElementIsTheSame(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { 4 }, new int[] { 4, 4, 4, 4 }, 1);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void selectsByFrequencyRatherThanValue(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { 9 }, new int[] { 1, 2, 2, 9, 9, 9 }, 1);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void selectsFrequentSmallValueOverRareLargeValue(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { 1 }, new int[] { 1, 1, 1, 2, 2, 99 }, 1);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void returnsAllDistinctValuesWhenKEqualsDistinctCount(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { 3, 5, 8 }, new int[] { 8, 3, 5 }, 3);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void handlesNegativeNumbersAndZero(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { -2, 0 }, new int[] { -2, 0, -2, 5, 0, -2 }, 2);
    }

    @ParameterizedTest(name = "{0}")
    @EnumSource(Implementation.class)
    void includesTiedValuesWhenBothBelongInTheTopK(Implementation implementation) {
        assertTopKFrequent(implementation, new int[] { 4, 6 }, new int[] { 4, 6, 1, 4, 6 }, 2);
    }

    private void assertTopKFrequent(Implementation implementation, int[] expected, int[] nums, int k) {
        int[] actual = implementation.solve(nums, k);

        // The problem allows the result in any order.
        Arrays.sort(expected);
        Arrays.sort(actual);
        assertArrayEquals(expected, actual);
    }

    enum Implementation {
        STANDARD,
        OPTIMIZED;

        int[] solve(int[] nums, int k) {
            var problem = new TopKFrequentProblem();
            return switch (this) {
                case STANDARD -> problem.topKFrequent(nums, k);
                case OPTIMIZED -> problem.topKFrequentOptimized(nums, k);
            };
        }
    }
}
