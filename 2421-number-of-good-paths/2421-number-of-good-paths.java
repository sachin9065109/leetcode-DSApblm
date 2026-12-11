class Solution {

    int[] parent;
    int[] rank;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) {
            return;
        }

        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public int numberOfGoodPaths(int[] vals, int[][] edges) {

        int n = vals.length;

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        List<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> Integer.compare(vals[a], vals[b]));

        int ans = n;

        for (int i = 0; i < n; ) {

            int j = i;

            while (j < n && vals[order[j]] == vals[order[i]]) {
                j++;
            }

            for (int k = i; k < j; k++) {
                int node = order[k];

                for (int neighbor : graph[node]) {
                    if (vals[neighbor] <= vals[node]) {
                        union(node, neighbor);
                    }
                }
            }

            Map<Integer, Integer> count = new HashMap<>();

            for (int k = i; k < j; k++) {
                int root = find(order[k]);
                count.put(root, count.getOrDefault(root, 0) + 1);
            }

            for (int c : count.values()) {
                ans += c * (c - 1) / 2;
            }

            i = j;
        }

        return ans;
    }
}
