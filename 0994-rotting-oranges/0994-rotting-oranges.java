class Solution {
    public int orangesRotting(int[][] grid) {
        int freshOrange = 0;
        int minute = 0;
        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 2) {
                    q.offer(new int[]{i, j});
                } else if(grid[i][j] == 1) {
                    freshOrange+=1;
                }
            }
        }
        while(!q.isEmpty() && freshOrange > 0) {
            int size = q.size();
            for(int i = 0; i < size; i++) {
                int[] cell = q.poll();
                int row = cell[0];
                int col = cell[1];
                for (int dir = 0; dir < 4; dir++) {
                    int nextRow = row + dRow[dir];
                    int nextCol = col + dCol[dir];

                    if (nextRow >= 0 && nextRow < grid.length &&
                        nextCol >= 0 && nextCol < grid[0].length &&
                        grid[nextRow][nextCol] == 1) {

                        grid[nextRow][nextCol] = 2;
                        freshOrange-=1;
                        q.offer(new int[]{nextRow, nextCol});
                    }
                }
            }

            minute++;
        }
        if (freshOrange > 0) return -1;
        return minute;
    }
}