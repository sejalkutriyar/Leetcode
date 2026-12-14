class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxheap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : stones) {
            maxheap.add(i);
        }
        while(maxheap.size()>1){
            int a = maxheap.poll();
            int b = maxheap.poll();
            if(a!=b){
                maxheap.add(a-b);
            }
        }
        return maxheap.isEmpty() ? 0 : maxheap.peek();
    }
}