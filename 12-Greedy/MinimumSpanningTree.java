
class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int n = adj.size();

        boolean[] vis = new boolean[n];

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        pq.offer(new int[]{0, 0});

        int sum = 0;

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();

            int wt = cur[0];
            int node = cur[1];

            if (vis[node]) continue;

            vis[node] = true;
            sum += wt;

            for (ArrayList<Integer> e : adj.get(node)) {
                int v = e.get(0);
                int w = e.get(1);

                if (!vis[v]) {
                    pq.offer(new int[]{w, v});
                }
            }
        }

        return sum;
    }
}
