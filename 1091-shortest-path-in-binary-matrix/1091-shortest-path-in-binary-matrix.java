class Solution {
    int n, m, min;
    int[][] dist;

    public int shortestPathBinaryMatrix(int[][] grid) {
        n = grid.length;
        m = grid[0].length;
        min = Integer.MAX_VALUE;

        if(grid[0][0] == 1 || grid[n-1][m-1] == 1) {
            return -1;
        }

        dist = new int[n][m];

        for(int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        findshortpath(grid, 0, 0, 1);

        return min == Integer.MAX_VALUE ? -1 : min;
    }

    public void findshortpath(int[][] grid, int i, int j, int count) {

        if(i < 0 || j < 0 || i >= n || j >= m
                || grid[i][j] == 1) {
            return;
        }

        if(count >= dist[i][j]) {
            return;
        }

        // Chebyshev distance pruning
        int remaining = Math.max(n-1-i, m-1-j);

        if(count + remaining >= min) {
            return;
        }

        dist[i][j] = count;

        if(i == n-1 && j == m-1) {
            min = count;
            return;
        }

        // Prioritize directions towards destination
        findshortpath(grid, i+1, j+1, count+1);
        findshortpath(grid, i+1, j, count+1);
        findshortpath(grid, i, j+1, count+1);
        findshortpath(grid, i+1, j-1, count+1);
        findshortpath(grid, i-1, j+1, count+1);
        findshortpath(grid, i-1, j, count+1);
        findshortpath(grid, i, j-1, count+1);
        findshortpath(grid, i-1, j-1, count+1);
    }
}