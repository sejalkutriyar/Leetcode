class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            boolean[] vis = new boolean[n + 1];
            if(isCycle(adj, u, v, vis)){
                return edge;
            }

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return new int[0];
    }

    public boolean isCycle(ArrayList<ArrayList<Integer>> adj, int src, int dest, boolean[] vis){
        if(src == dest){
            return true;
        }

        vis[src] = true;
        for(int x : adj.get(src)){
            if(!vis[x]){
                if(isCycle(adj, x, dest, vis)){
                    return true;
                }
            }
        }
        return false;
    }
}