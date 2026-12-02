

class Solution {
    public boolean check(int node ,int col , ArrayList<ArrayList<Integer>> adj, int[] color){
        color[node] =  col ; 

        for(int adjNode : adj.get(node)){
            if(color[adjNode] == -1){
                if(check(adjNode,  1-col , adj , color) == false){
                    return false; 
                }
            }
            else if(color[adjNode] == col){
                return false; 
            }
        }
        return true ; 
    }
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size() ;
        int m = adj.get(0).size() ; 
        int color[] = new int[n]; 
        Arrays.fill(color, -1); 

        for(int i = 0 ; i<n ; i++){
            if(color[i] == -1 ){
                if(check(i, 0,  adj , color) == false){
                    return false; 
                }
            }
        }
        return true ; 
    }
}