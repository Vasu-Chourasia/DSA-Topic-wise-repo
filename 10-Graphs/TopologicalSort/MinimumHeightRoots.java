
class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();

        if (n == 1) {
            ans.add(0);
            return ans;
        }

        int[] deg = new int[n];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            deg[i] = adj.get(i).size();
            if (deg[i] == 1) q.add(i);
        }

        int rem = n;

        while (rem > 2) {
            int sz = q.size();
            rem -= sz;

            for (int i = 0; i < sz; i++) {
                int u = q.poll();

                for (int v : adj.get(u)) {
                    deg[v]--;
                    if (deg[v] == 1) q.add(v);
                }
            }
        }

        while (!q.isEmpty()) ans.add(q.poll());

        return ans;
    }
}
