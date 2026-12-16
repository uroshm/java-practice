package practice.java.amazon.minLoadingDocks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MinLoadingDocksTest {
    private final MinLoadingDocks loadingDocks = new MinLoadingDocks();

    @Test
    void handlesExampleAndReusesDockAtDeparture() {
        int[][] intervals = { { 1, 4 }, { 2, 5 }, { 4, 6 }, { 7, 9 } };
        assertEquals(2, loadingDocks.minLoadingDocks(intervals));
    }

    @Test
    void handlesUnsortedAndNestedIntervals() {
        int[][] intervals = { { 3, 4 }, { 1, 10 }, { 2, 8 }, { 5, 6 } };
        assertEquals(3, loadingDocks.minLoadingDocks(intervals));
    }

    @Test
    void handlesSimultaneousArrivalsAndDepartures() {
        int[][] intervals = { { 1, 3 }, { 1, 3 }, { 3, 5 }, { 3, 5 }, { 3, 5 } };
        assertEquals(3, loadingDocks.minLoadingDocks(intervals));
    }

    @Test
    void handlesEmptyAndZeroDurationIntervals() {
        assertEquals(0, loadingDocks.minLoadingDocks(new int[0][]));
        assertEquals(1, loadingDocks.minLoadingDocks(new int[][] { { 1, 1 }, { 1, 2 }, { 2, 2 } }));
    }
}
