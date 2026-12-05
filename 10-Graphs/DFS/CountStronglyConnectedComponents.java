
class Solution {
    public void dfs1(int node, ArrayList<ArrayList<Integer>> adj, boolean[] vis, Stack<Integer> st) {
        vis[node] = true;
        for (int next : adj.get(node)) {
            if (!vis[next]) dfs1(next, adj, vis, st);
        }
        st.push(node);
    }
    public void dfs2(int node, ArrayList<ArrayList<Integer>> rev, boolean[] vis) {
        vis[node] = true;
        for (int next : rev.get(node)) {
            if (!vis[next]) dfs2(next, rev, vis);
        }
    }
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] vis = new boolean[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (!vis[i]) dfs1(i, adj, vis, st);
        }
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < n; i++) rev.add(new ArrayList<>());
        for (int i = 0; i < n; i++) {
            for (int next : adj.get(i)) rev.get(next).add(i);
        }
        Arrays.fill(vis, false);
        int count = 0;
        while (!st.isEmpty()) {
            int node = st.pop();
            if (!vis[node]) {
                dfs2(node, rev, vis);
                count++;
            }
        }
        return count;
    }
}
