package practice.java.largestIsland;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class LargestIslandProblemTest {

    @Test
    void findsLargestOfMultipleIslands() {
        // The left island has 5 cells; the right island has 3.
        // The left island branches, so DFS must combine results from different
        // directions.
        int[][] grid = {
                { 0, 0, 0, 0, 0, 0, 0, 0 },
                { 0, 0, 1, 0, 0, 1, 0, 0 },
                { 0, 1, 1, 1, 0, 1, 1, 0 },
                { 0, 0, 1, 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0, 0, 0, 0 }
        };

        assertEquals(5, new LargestIslandProblem().findLargestIsland(grid));
    }

    @Test
    void doesNotConnectDiagonalCells() {
        int[][] grid = {
                { 0, 0, 0, 0 },
                { 0, 1, 0, 0 },
                { 0, 0, 1, 0 },
                { 0, 0, 0, 0 }
        };

        assertEquals(1, new LargestIslandProblem().findLargestIsland(grid));
    }

    @Test
    void countsIslandTouchingEveryBoundary() {
        int[][] grid = {
                { 1, 1, 1 },
                { 1, 1, 1 }
        };

        assertEquals(6, new LargestIslandProblem().findLargestIsland(grid));
    }

    @Test
    void returnsZeroForEmptyGrid() {
        assertEquals(0, new LargestIslandProblem().findLargestIsland(new int[0][0]));
    }

    @Test
    void test2() {
        int[][] grid = { { 1, 1 } };

        assertEquals(2, new LargestIslandProblem().findLargestIsland(grid));
    }
}
