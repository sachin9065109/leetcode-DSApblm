class Solution {
    public long minimumRemoval(int[] beans) {
        Arrays.sort(beans);

        long total = 0;
        for (int bean : beans) {
            total += bean;
        }

        long ans = Long.MAX_VALUE;
        int n = beans.length;

        for (int i = 0; i < n; i++) {
            long remaining = (long) beans[i] * (n - i);
            long removed = total - remaining;
            ans = Math.min(ans, removed);
        }

        return ans;
    }
}