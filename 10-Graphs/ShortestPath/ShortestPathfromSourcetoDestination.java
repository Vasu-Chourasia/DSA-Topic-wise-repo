
class Solution {

    private long[] dijkstra(
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int start) {

        int n = adj.size();

        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));

        dist[start] = 0;
        pq.offer(new long[]{start, 0});

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            int u = (int) curr[0];
            long d = curr[1];

            if (d != dist[u]) {
                continue;
            }

            for (ArrayList<Integer> edge : adj.get(u - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                long newDist = d + w;

                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    pq.offer(new long[]{v, newDist});
                }
            }
        }

        return dist;
    }

    public ArrayList<Integer> shortestPath(
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int src, int dest) {

        long[] fromSrc = dijkstra(adj, src);
        long[] fromDest = dijkstra(adj, dest);

        ArrayList<Integer> ans = new ArrayList<>();

        if (fromSrc[dest] == Long.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }

        int n = adj.size();
        long shortestDist = fromSrc[dest];

        ans.add(src);

        int current = src;

        while (current != dest) {

            int next = -1;

            for (ArrayList<Integer> edge : adj.get(current - 1)) {

                int v = edge.get(0);
                int w = edge.get(1);

                if (fromSrc[current] + w + fromDest[v]
                        == shortestDist) {

                    if (next == -1 || v < next) {
                        next = v;
                    }
                }
            }

            if (next == -1) {
                return new ArrayList<>(Arrays.asList(-1));
            }

            current = next;
            ans.add(current);
        }

        return ans;
    }
}
