
class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size(), ans = Integer.MAX_VALUE;

        for (int u = 0; u < n; u++) {
            for (ArrayList<Integer> e : adj.get(u)) {
                int v = e.get(0), w = e.get(1);
                if (u >= v) continue;

                int[] dist = new int[n];
                Arrays.fill(dist, Integer.MAX_VALUE);

                PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
                dist[u] = 0;
                pq.offer(new int[]{u, 0});

                while (!pq.isEmpty()) {
                    int[] cur = pq.poll();
                    int node = cur[0], d = cur[1];

                    if (d != dist[node]) continue;
                    if (node == v) break;

                    for (ArrayList<Integer> edge : adj.get(node)) {
                        int next = edge.get(0), wt = edge.get(1);

                        if ((node == u && next == v) || (node == v && next == u))
                            continue;

                        if (dist[next] > d + wt) {
                            dist[next] = d + wt;
                            pq.offer(new int[]{next, dist[next]});
                        }
                    }
                }

                if (dist[v] != Integer.MAX_VALUE)
                    ans = Math.min(ans, dist[v] + w);
            }
        }

        return ans;
    }
}
