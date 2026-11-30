class Solution {
    static final int MOD = 1000000007;
    public int dfs(int node , int dest , ArrayList<ArrayList<Integer>> adj , int dp[]){
        if(node == dest) return 1 ;
        if(dp[node] != -1) return dp[node] ;

        long ways = 0 ; 
        for(int adjNode : adj.get(node)){
            ways = (ways + dfs(adjNode , dest , adj, dp)) % MOD ; 
        }
        return dp[node] = (int) ways;
    }
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int source, int destination) {
        int V = adj.size(); 
        int dp[] = new int[V]; 
        Arrays.fill(dp , -1); 
        return dfs(source , destination , adj , dp); 
    }
}