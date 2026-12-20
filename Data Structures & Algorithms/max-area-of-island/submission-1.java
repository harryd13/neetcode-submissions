class Solution {
    int area = 0;
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dfs(grid, i, j);
                    ans = Math.max(ans, area);
                    area = 0;
                }
            }
        }
        return ans;
    }
    private void dfs(int[][] grid, int i, int j) {
        int m = grid.length;
        int n = grid[0].length;

        // Base condition
        if (i < 0 || i >= m ||
            j < 0 || j >= n ||
            grid[i][j] == 0) {
            return;
        }
        // increase area
        area += 1;
        // Mark as visited
        grid[i][j] = 0;
        

        // Explore neighbours
        dfs(grid, i - 1, j);
        dfs(grid, i, j - 1);
        dfs(grid, i + 1, j);
        dfs(grid, i, j + 1);
    }
}
