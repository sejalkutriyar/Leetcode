class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> map = new HashMap<>();
        for(String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
            if(map.get(a).equals(map.get(b))) {
                return a.compareTo(b);
            }
            return map.get(b) - map.get(a);
        });
        heap.addAll(map.keySet());
        List<String> ans = new ArrayList<>();
        while(k > 0) {
            ans.add(heap.poll());
            k--;
        }
        return ans;
        
    }
}