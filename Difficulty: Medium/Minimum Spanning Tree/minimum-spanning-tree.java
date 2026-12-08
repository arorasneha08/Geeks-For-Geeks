class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();

        boolean[] visited = new boolean[V];

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, 0});

        int mstWeight = 0;

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int weight = current[0];
            int node = current[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            mstWeight += weight;

            for (ArrayList<Integer> edge : adj.get(node)) {

                int adjNode = edge.get(0);
                int edgeWeight = edge.get(1);

                if (!visited[adjNode]) {
                    pq.offer(new int[]{edgeWeight, adjNode});
                }
            }
        }

        return mstWeight;
    }
}

