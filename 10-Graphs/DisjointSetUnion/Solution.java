
class Solution {
    int[] parent, rank;

    int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }

    boolean union(int u, int v) {
        int pu = find(u);
        int pv = find(v);

        if (pu == pv) return false;

        if (rank[pu] < rank[pv]) {
            parent[pu] = pv;
        } else if (rank[pu] > rank[pv]) {
            parent[pv] = pu;
        } else {
            parent[pv] = pu;
            rank[pu]++;
        }

        return true;
    }

    public boolean isTree(int V, int[][] edges) {
        if (edges.length != V - 1) return false;

        parent = new int[V];
        rank = new int[V];

        for (int i = 0; i < V; i++)
            parent[i] = i;

        for (int[] edge : edges) {
            if (!union(edge[0], edge[1]))
                return false;
        }

        return true;
    }
}
