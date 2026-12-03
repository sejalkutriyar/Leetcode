class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image.length == 0) return image;
        int iniColor = image[sr][sc];
        dfs(image, sr, sc, color, iniColor);
        return image;
    }

    public void dfs(int[][] image, int sr, int sc, int newColor, int iniColor){
        if(sr <0||sr>=image.length||sc<0||sc>=image[0].length||
            image[sr][sc]==newColor|| image[sr][sc] != iniColor)
                return;

        image[sr][sc] = newColor;
        dfs(image, sr+1, sc, newColor, iniColor);
        dfs(image, sr-1, sc, newColor, iniColor);
        dfs(image, sr, sc+1, newColor, iniColor);
        dfs(image, sr, sc-1, newColor, iniColor);
    }
}