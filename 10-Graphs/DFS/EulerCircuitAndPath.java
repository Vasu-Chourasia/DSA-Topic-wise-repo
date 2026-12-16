
class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size(), odd = 0;

        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() % 2 != 0) odd++;
        }

        if (odd != 0 && odd != 2) return 0;

        int start = -1;
        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty()) {
                start = i;
                break;
            }
        }

        if (start == -1) return 2;

        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (!adj.get(i).isEmpty() && !visited[i]) return 0;
        }

        return odd == 0 ? 2 : 1;
    }
}
