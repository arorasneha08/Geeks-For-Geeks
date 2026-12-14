class Solution {
        private void dfs(int node, int[] vis, List<Integer>[] adj) {
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(node);
            vis[node] = 1;

            while (!stack.isEmpty()) {
                int currNode = stack.pop();

                for (int neighbor : adj[currNode]) {
                    if (vis[neighbor] == 0) {
                        stack.push(neighbor);
                        vis[neighbor] = 1;
                    }
                }
            }
        }

        private int dfsCount(int node, int[] vis, List<Integer>[] adj) {
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(node);
            vis[node] = 1;
            int count = 0;

            while (!stack.isEmpty()) {
                int currNode = stack.pop();
                count++;

                for (int neighbor : adj[currNode]) {
                    if (vis[neighbor] == 0) {
                        stack.push(neighbor);
                        vis[neighbor] = 1;
                    }
                }
            }

            return count;
        }

        private int findMotherVertex(int V, List<Integer>[] adj) {
            int[] vis = new int[V + 1];
            int motherVertex = 0;

            for (int i = 1; i <= V; i++) {
                if (vis[i] == 0) {
                    dfs(i, vis, adj);
                    motherVertex = i;
                }
            }

            Arrays.fill(vis, 0);
            dfs(motherVertex, vis, adj);

            for (int i = 1; i <= V; i++) {
                if (vis[i] == 0) return -1;
            }

            return motherVertex;
        }

        public int reachableRooms(int n, int[][] gates) {
            //code here
            @SuppressWarnings("unchecked")
            List<Integer>[] adj = new ArrayList[n + 1];
            @SuppressWarnings("unchecked")
            List<Integer>[] adjT = new ArrayList[n + 1];

            for (int i = 1; i <= n; i++) {
                adj[i] = new ArrayList<>();
                adjT[i] = new ArrayList<>();
            }

            for (int[] gate : gates) {
                int u = gate[0];
                int v = gate[1];
                adj[u].add(v);
                adjT[v].add(u);
            }

            int motherVertex = findMotherVertex(n, adjT);
            if (motherVertex == -1) return 0;

            int[] vis = new int[n + 1];
            return dfsCount(motherVertex, vis, adj);
    }
}
