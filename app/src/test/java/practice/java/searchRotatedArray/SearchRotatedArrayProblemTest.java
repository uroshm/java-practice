package practice.java.searchRotatedArray;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SearchRotatedArrayProblemTest {

    @Test
    void test1() {
        var nums = new int[] { 4, 5, 6 };
        var target = 7;
        assertEquals(-1, new SearchRotatedArrayProblem().search(nums, target));
    }
}
