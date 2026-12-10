
class Solution {
    public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int ans = Integer.MAX_VALUE;

        for (int s = 0; s < n; s++) {
            int[] dist = new int[n];
            int[] par = new int[n];

            Arrays.fill(dist, -1);
            Arrays.fill(par, -1);

            Queue<Integer> q = new LinkedList<>();
            q.add(s);
            dist[s] = 0;

            while (!q.isEmpty()) {
                int u = q.poll();

                for (int v : adj.get(u)) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        par[v] = u;
                        q.add(v);
                    } 
                    else if (par[u] != v) {
                        ans = Math.min(ans, dist[u] + dist[v] + 1);
                    }
                }
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
