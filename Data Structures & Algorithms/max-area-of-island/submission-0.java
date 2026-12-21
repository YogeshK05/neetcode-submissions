class Solution {
    int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int maxAreaOfIsland(int[][] grid) {
        int ans = 0, m = grid.length, n = grid[0].length;
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) if (grid[i][j] == 1) ans = Math.max(ans, bfs(grid, m, n, i, j));
        return ans;
    }
    private int bfs(int[][] grid, int m, int n, int i, int j) {
        grid[i][j] = 0;
        int area = 1;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{i, j});
        while (q.size() > 0) {
            int size = q.size();
            for (int s = 0; s < size; s++) {
                int[] curr = q.remove();
                for (int[] d: dirs) {
                    int dx = d[0] + curr[0], dy = d[1] + curr[1];
                    if (dx > -1 && dx < m && dy > -1 && dy < n && grid[dx][dy] == 1) {
                        q.add(new int[]{dx, dy});
                        grid[dx][dy] = 0;
                        area++;
                    }
                }
            }
        }
        return area;
    }
}