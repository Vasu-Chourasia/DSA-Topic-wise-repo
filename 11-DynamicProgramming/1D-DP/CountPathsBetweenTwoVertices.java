
class Solution {
    public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        int mod = 1000000007;

        int[] indegree = new int[n];
        long[] dp = new long[n];

        for (int i = 0; i < n; i++) {
            for (int neighbor : adj.get(i)) {
                indegree[neighbor]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        dp[u] = 1;

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int neighbor : adj.get(node)) {
                dp[neighbor] = (dp[neighbor] + dp[node]) % mod;

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    q.offer(neighbor);
                }
            }
        }

        return (int) dp[v];
    }
}
