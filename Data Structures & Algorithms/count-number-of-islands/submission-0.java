class Solution {
    int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int numIslands(char[][] grid) {
        int ans = 0, m = grid.length, n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    bfs(grid, m, n, i, j);
                    ans++;
                }
            }
        }
        return ans;
    }
    private void bfs(char[][] grid, int m, int n, int x, int y) {
        grid[x][y] = '0';
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] {x, y});
        while (q.size() > 0) {
            int size = q.size();
            for (int s = 0; s < size; s++) {
                int[] curr = q.remove();
                for (int[] d : dirs) {
                    int dx = curr[0] + d[0], dy = curr[1] + d[1];
                    if (dx > -1 && dx < m && dy > -1 && dy < n && grid[dx][dy] == '1') {
                        grid[dx][dy] = '0';
                        q.add(new int[] {dx, dy});
                    }
                }
            }
        }
    }
}