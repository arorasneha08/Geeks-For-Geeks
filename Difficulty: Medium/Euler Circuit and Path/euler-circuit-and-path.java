class Solution {
    private void dfs(int node , ArrayList<ArrayList<Integer>> adj , boolean visited[]){
        visited[node] = true ; 

        for(int adjNode : adj.get(node)){
            if(visited[adjNode] == false){
                dfs(adjNode , adj , visited); 
            }
        }
    }
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();
        boolean[] visited = new boolean[V];

        int start = -1;
        int oddCount = 0;

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0) {
                start = i;
            }

            if (adj.get(i).size() % 2 != 0) {
                oddCount++;
            }
        }
        if (start == -1) {
            return 2;
        }
        dfs(start, adj, visited);

        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }
        }
        if (oddCount == 0) {
            return 2;
        }

        if (oddCount == 2) {
            return 1;
        }

        return 0;
    }
}