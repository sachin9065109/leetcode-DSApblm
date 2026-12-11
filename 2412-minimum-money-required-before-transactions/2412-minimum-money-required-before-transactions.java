
class Solution {
    public long minimumMoney(int[][] transactions) {

        long totalLoss = 0;
        long maxRequired = 0;

        for (int[] t : transactions) {
            long cost = t[0];
            long cashback = t[1];

            totalLoss += Math.max(0L, cost - cashback);

            maxRequired = Math.max(
                maxRequired,
                Math.min(cost, cashback)
            );
        }

        return totalLoss + maxRequired;
    }
}
