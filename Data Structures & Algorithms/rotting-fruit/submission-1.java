class Solution {
    int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int orangesRotting(int[][] grid) {
        int ans = -1, m = grid.length, n = grid[0].length, fresh = 0;
        Queue<int[]> q = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2)
                    q.add(new int[] {i, j});
                fresh += grid[i][j] == 1 ? 1 : 0;
            }
        }
        if (fresh == 0)
            return 0;
        while (q.size() > 0) {
            int size = q.size();
            ans++;
            for (int s = 0; s < size; s++) {
                int[] curr = q.remove();
                if (grid[curr[0]][curr[1]] == 1)
                    fresh--;
                grid[curr[0]][curr[1]] = 0;
                for (int[] d : dirs) {
                    int dx = d[0] + curr[0], dy = d[1] + curr[1];
                    if (dx > -1 && dx < m && dy > -1 && dy < n && grid[dx][dy] == 1) {
                        q.add(new int[] {dx, dy});
                    }
                }
            }
            if (fresh == 0)
                break;
        }
        if (fresh != 0)
            return -1;
        return ans;
    }
}