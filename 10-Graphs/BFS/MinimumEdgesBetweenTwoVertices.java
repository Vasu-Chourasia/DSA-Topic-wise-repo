
class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.offer(u);
        visited[u] = true;

        int distance = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            for (int i = 0; i < size; i++) {
                int node = q.poll();

                if (node == v) {
                    return distance;
                }

                for (int neighbor : adj.get(node)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        q.offer(neighbor);
                    }
                }
            }

            distance++;
        }

        return -1;
    }
}
