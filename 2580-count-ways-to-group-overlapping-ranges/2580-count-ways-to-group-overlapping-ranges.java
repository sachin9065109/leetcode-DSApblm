class Solution {
    public int countWays(int[][] ranges) {
        Arrays.sort(ranges, (a, b) -> Integer.compare(a[0], b[0]));

        long MOD = 1000000007;
        int count = 0;
        int end = -1;

        for (int[] range : ranges) {
            if (range[0] > end) {
                count++;
                end = range[1];
            } else {
                end = Math.max(end, range[1]);
            }
        }

        long ans = 1;

        for (int i = 0; i < count; i++) {
            ans = (ans * 2) % MOD;
        }

        return (int) ans;
    }
}
