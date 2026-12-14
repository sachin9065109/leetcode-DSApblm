class Solution {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        int n = vals.length;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            adj.get(u).add(vals[v]);
            adj.get(v).add(vals[u]);
        }

        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            List<Integer> neighbors = adj.get(i);

            neighbors.sort(Collections.reverseOrder());

            int sum = vals[i];

            for (int j = 0; j < Math.min(k, neighbors.size()); j++) {
                if (neighbors.get(j) <= 0) {
                    break;
                }

                sum += neighbors.get(j);
            }

            ans = Math.max(ans, sum);
        }

        return ans;
    }
}
