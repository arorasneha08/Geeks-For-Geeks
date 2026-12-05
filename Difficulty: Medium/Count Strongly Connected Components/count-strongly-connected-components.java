class Solution {
    // Function to find number of strongly connected components in the graph.
    private void dfs(int node , int[] visited , Stack<Integer> st , ArrayList<ArrayList<Integer>> adj){
        visited[node] = 1;
        for (int adjNode : adj.get(node)) {
            if (visited[adjNode] == 0) {
                dfs(adjNode, visited, st, adj);
            }
        }
        st.push(node);
    }

    private void dfs2(int node, int[] visited, Stack<Integer> st, ArrayList<ArrayList<Integer>> adjRev) {
        visited[node] = 1;
        for (int adjNode : adjRev.get(node)) {  // Fixed incorrect adjacency reference
            if (visited[adjNode] == 0) {
                dfs2(adjNode, visited, st, adjRev);
            }
        }
        st.push(node);
    }

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int visited[] = new int[n];

        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (visited[i] == 0) {
                dfs(i, visited, st, adj);
            }
        }

        // Create reversed adjacency list
        ArrayList<ArrayList<Integer>> adjRev = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjRev.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int adjNode : adj.get(i)) {  // Fixed graph reversal logic
                adjRev.get(adjNode).add(i);
            }
        }

        // Reset visited array
        Arrays.fill(visited, 0);

        // Count strongly connected components
        int scc = 0;
        while (!st.isEmpty()) {
            int node = st.pop();
            if (visited[node] == 0) { 
                scc++;
                Stack<Integer> tempStack = new Stack<>();
                dfs2(node, visited, tempStack, adjRev);
            }
        }
        return scc;
    }
}