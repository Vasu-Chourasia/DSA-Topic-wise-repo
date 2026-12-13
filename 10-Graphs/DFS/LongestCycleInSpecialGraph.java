
class Solution {
    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] vis = new boolean[n];
        int[] dist = new int[n];

        Arrays.fill(dist, -1);

        int ans = -1;

        for (int i = 0; i < n; i++) {
            if (vis[i]) continue;

            int node = i;
            int d = 0;

            while (node != -1 && !vis[node]) {
                vis[node] = true;
                dist[node] = d++;

                if (adj.get(node).isEmpty()) {
                    node = -1;
                } else {
                    node = adj.get(node).get(0);
                }
            }

            if (node != -1 && dist[node] != -1) {
                ans = Math.max(ans, d - dist[node]);
            }

            // Mark nodes from this traversal as completed
            node = i;
            while (node != -1 && dist[node] != -1) {
                int next = adj.get(node).isEmpty() ? -1 : adj.get(node).get(0);
                dist[node] = -1;
                node = next;
            }
        }

        return ans;
    }
}
