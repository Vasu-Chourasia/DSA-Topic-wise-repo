
class Solution {
    private int[] bfs(ArrayList<ArrayList<Integer>> adj, int src) {
        int n = adj.size();
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        dist[src] = 0;
        int far = src;

        while (!q.isEmpty()) {
            int u = q.poll();

            for (int v : adj.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);

                    if (dist[v] > dist[far]) {
                        far = v;
                    }
                }
            }
        }

        return new int[]{far, dist[far]};
    }

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int[] a = bfs(adj, 0);
        int[] b = bfs(adj, a[0]);
        return b[1];
    }
}
