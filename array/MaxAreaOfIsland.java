package array;

/**
 * @author sarvo on 2/17/21.
 *
 * Given a non-empty 2D array grid of 0's and 1's, an island is a group of 1's (representing land)
 * connected 4-directionally (horizontal or vertical.)
 *
 * You may assume all four edges of the grid are surrounded by water.
 *
 * Find the maximum area of an island in the given 2D array. (If there is no island, the maximum area is 0.)
 *
 * Example 1:
 *
 * [[0,0,1,0,0,0,0,1,0,0,0,0,0],
 *  [0,0,0,0,0,0,0,1,1,1,0,0,0],
 *  [0,1,1,0,1,0,0,0,0,0,0,0,0],
 *  [0,1,0,0,1,1,0,0,1,0,1,0,0],
 *  [0,1,0,0,1,1,0,0,1,1,1,0,0],
 *  [0,0,0,0,0,0,0,0,0,0,1,0,0],
 *  [0,0,0,0,0,0,0,1,1,1,0,0,0],
 *  [0,0,0,0,0,0,0,1,1,0,0,0,0]]
 *
 * Given the above grid, return 6. Note the answer is not 11, because the island must be connected 4-directionally.
 */
public class MaxAreaOfIsland {

    public static int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int maxArea = 0;

        int rows = grid.length, cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                maxArea = Math.max(maxArea, dfs(grid, i, j));
            }
        }

        return maxArea;
    }

    public static int dfs(int[][] grid, int rowIdx, int colIdx) {
        if (rowIdx < 0 || colIdx < 0 || rowIdx >= grid.length || colIdx >= grid[0].length) {
            return 0;
        }

        if (grid[rowIdx][colIdx] == 0) {
            return 0;
        }

        grid[rowIdx][colIdx] = 0;
        return 1 + dfs(grid, rowIdx + 1, colIdx) + dfs(grid, rowIdx - 1, colIdx)
                + dfs(grid, rowIdx, colIdx + 1) + dfs(grid, rowIdx, colIdx - 1);
    }
}
