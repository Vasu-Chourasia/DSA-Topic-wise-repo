
class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        int n = adj.size();
        int[] color = new int[n];

        return solve(0, adj, m, color);
    }
    private boolean solve(int node, ArrayList<ArrayList<Integer>> adj, int m, int[] color) {
        if (node == adj.size()) {
            return true;
        }
        for (int c = 1; c <= m; c++) {
            boolean safe = true;
            for (int neighbor : adj.get(node)) {
                if (color[neighbor] == c) {
                    safe = false;
                    break;
                }
            }
            if (safe) {
                color[node] = c;
                if (solve(node + 1, adj, m, color)) {
                    return true;
                }
                color[node] = 0;
            }
        }
        return false;
    }
}
