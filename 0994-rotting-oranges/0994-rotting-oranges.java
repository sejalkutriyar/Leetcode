class Solution {
    public int orangesRotting(int[][] grid) {
        int count = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 2){
                    markisland(grid, i, j, 2);
                }
            }
        }
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    return -1;
                }
                if(grid[i][j] >= 2){
                    count = Math.max(count, grid[i][j] - 2);
                }
            }
        }
        return count;
    }
    public void markisland(int[][] grid, int i, int j, int time){
        int n = grid.length;
        int m = grid[0].length;
        if(i >= n || i < 0 || j >= m || j < 0 ||
           grid[i][j] == 0 ||
           (grid[i][j] > 1 && grid[i][j] <= time && time != 2)){
            return;
        }
        grid[i][j] = time;
        markisland(grid, i+1, j, time+1);
        markisland(grid, i-1, j, time+1);
        markisland(grid, i, j+1, time+1);
        markisland(grid, i, j-1, time+1);
    }
}