package practice.java.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SearchRotatedArrayProblemTest {

    @Test
    void test1() {
        var nums = new int[] { 4, 5, 6, 7, 0, 1, 2 };
        var target = 3;
        assertEquals(-1, new SearchRotatedArrayProblem().search(nums, target));
    }

    @Test
    void test2() {
        var nums = new int[] { 4, 5, 6, 7, 0, 1, 2 };
        var target = 0;
        assertEquals(4, new SearchRotatedArrayProblem().search(nums, target));
    }

    @Test
    void test3() {
        var nums = new int[] { 3, 1 };
        var target = 1;
        assertEquals(1, new SearchRotatedArrayProblem().search(nums, target));
    }
}
