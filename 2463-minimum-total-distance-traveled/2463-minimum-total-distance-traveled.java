class Solution {
    public long minimumTotalDistance(List<Integer> robot, int[][] factory) {

        Collections.sort(robot);

        Arrays.sort(factory, (a, b) -> Integer.compare(a[0], b[0]));

        int m = robot.size();
        int n = factory.length;

        long[][] dp = new long[n + 1][m + 1];

        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], Long.MAX_VALUE / 2);
        }

        dp[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            int position = factory[i - 1][0];
            int limit = factory[i - 1][1];

            for (int j = 0; j <= m; j++) {
                dp[i][j] = dp[i - 1][j];

                long distance = 0;

                for (int k = 1; k <= limit && k <= j; k++) {
                    distance += Math.abs(
                        (long) robot.get(j - k) - position
                    );

                    dp[i][j] = Math.min(
                        dp[i][j],
                        dp[i - 1][j - k] + distance
                    );
                }
            }
        }

        return dp[n][m];
    }
}