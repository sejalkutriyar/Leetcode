class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                checkconnected(isConnected, i, visited);
                count++;
            }
        }
        return count;
    }
    public void checkconnected(int[][] isConnected,int i, boolean[] visited) {
        visited[i] = true;
        for (int j = 0; j < isConnected.length; j++) {
            if (isConnected[i][j] == 1 && !visited[j]) {
                checkconnected(isConnected, j, visited);
            }
        }
    }
}