class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adjList = convertToAdjList(numCourses, prerequisites);
        boolean vis[] = new boolean[numCourses];
        boolean[] pathVisited = new boolean[numCourses];

        for(int i = 0;i < numCourses;i++){
            if(!vis[i]){
                if(dfs(i, adjList, vis, pathVisited))
                    return false;
            }
        }
        return true;
    }
    public ArrayList<ArrayList<Integer>> convertToAdjList(int V, int[][] edges){
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i < V; i++){
            adjList.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            adjList.get(v).add(u);
        }
        return adjList;
    }

    public boolean dfs(int i, ArrayList<ArrayList<Integer>> adjList, boolean[] visited, boolean[] pathVisited){
        visited[i] = true;
        pathVisited[i] = true;
        
        for(int x : adjList.get(i)){
            if(!visited[x]){
                if(dfs(x, adjList, visited, pathVisited)){
                    return true;
                }
            }
            else if(pathVisited[x]){
                return true;
            }
        }
        pathVisited[i] = false;
        return false;
    }
}