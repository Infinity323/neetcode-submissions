class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    maxArea = Math.max(maxArea, dfs(grid, i, j));
                }
            }
        }
        return maxArea;
    }

    private int dfs(int[][] grid, int i, int j) {
        if (grid[i][j] == 0) {
            return 0;
        }
        grid[i][j] = 0;
        int area = 1;
        if (j < grid[0].length - 1)
            area += dfs(grid, i, j + 1);
        if (j > 0)
            area += dfs(grid, i, j - 1);
        if (i < grid.length - 1)
            area += dfs(grid, i + 1, j);
        if (i > 0)
            area += dfs(grid, i - 1, j);
        return area;
    }
}
