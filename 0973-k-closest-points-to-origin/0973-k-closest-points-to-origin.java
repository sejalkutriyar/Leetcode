class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        int[][] ans = new int[k][2];
        for(int i = 0; i < points.length; i++) {
            int dist = points[i][0] * points[i][0] + points[i][1] * points[i][1];
            heap.add(new int[]{dist, i});
            if(heap.size()>k) {
                heap.poll();
            }
        }
        int i = 0;
        for(int[] a : heap) {
            int idx = a[1];
            ans[i][0] = points[idx][0];
            ans[i][1]=  points[idx][1];
            i++;
        } 
        return ans;
    }
}