
class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] copy = new int[m][n];
        for (int i = 0; i < m; i++) {
            copy[i] = grid[i].clone();
        }

        int ans = count(copy);

        int[][] reversed = new int[m][n];

        for (int i = 0; i < m; i++) {
            reversed[i] = grid[m - 1 - i].clone();
        }

        ans += count(reversed);

        return ans;
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;

        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (grid[i][j] == 1) {
                    grid[i][j] = Math.min(
                        grid[i + 1][j - 1],
                        Math.min(grid[i + 1][j], grid[i + 1][j + 1])
                    ) + 1;

                    ans += grid[i][j] - 1;
                }
            }
        }

        return ans;
    }
}
