class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> rottenOranges = new ArrayDeque<>();
        int fresh = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    fresh++;
                }
                if (grid[i][j] == 2) {
                    rottenOranges.add(new int[] { i, j });
                }
            }
        }

        int minutes = 0;
        while (fresh > 0 && !rottenOranges.isEmpty()) {
            minutes++;
            List<int[]> newRotten = new ArrayList<>();
            int currentSize = rottenOranges.size();
            for (int i = 0; i < currentSize; i++) {
                int[] rottenOrange = rottenOranges.poll();
                newRotten.addAll(rot(grid, rottenOrange[0], rottenOrange[1]));
            }
            fresh -= newRotten.size();
            rottenOranges.addAll(newRotten);
            System.out.println(fresh);
        }
        return fresh == 0 ? minutes : -1;
    }

    private List<int[]> rot(int[][] grid, int i, int j) {
        List<int[]> newRotten = new ArrayList<>();
        if (j < grid[0].length - 1 && grid[i][j + 1] == 1) {
            grid[i][j + 1] = 2;
            newRotten.add(new int[] { i, j + 1 });
        }
        if (j > 0 && grid[i][j - 1] == 1) {
            grid[i][j - 1] = 2;
            newRotten.add(new int[] { i, j - 1 });
        }
        if (i < grid.length - 1 && grid[i + 1][j] == 1) {
            grid[i + 1][j] = 2;
            newRotten.add(new int[] { i + 1, j });
        }
        if (i > 0 && grid[i - 1][j] == 1) {
            grid[i - 1][j] = 2;
            newRotten.add(new int[] { i - 1, j });
        }
        return newRotten;
    }
}
