package practice.java.largestIsland;

public class LargestIslandProblem {
    int[][] grid;
    int numRows;
    int numCols;
    int islandSize = 0;

    int findLargestIsland(int[][] grid) {
        if (grid == null || grid.length == 0)
            return 0;

        this.grid = grid;
        numRows = grid.length;
        numCols = grid[0].length;

        if (numRows == 0 || numCols == 0)
            return 0;

        int largestIsland = 0;

        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numCols; c++) {
                if (grid[r][c] == 1) {
                    dfs(r, c);
                    largestIsland = Math.max(islandSize, largestIsland);
                    islandSize = 0;
                }
            }
        }

        return largestIsland;
    }

    private void dfs(int row, int col) {
        if (row < 0 || col < 0 || row >= numRows || col >= numCols || grid[row][col] == 0)
            return;
        if (grid[row][col] == 1) {
            islandSize++;
            grid[row][col] = 0;
        }
        dfs(row + 1, col);
        dfs(row - 1, col);
        dfs(row, col + 1);
        dfs(row, col - 1);
    }
}
