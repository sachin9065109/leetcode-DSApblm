class Solution {
    public long maxRunTime(int n, int[] batteries) {
        long left = 0;
        long right = 0;

        for (int battery : batteries) {
            right += battery;
        }

        right /= n;

        while (left < right) {
            long mid = left + (right - left + 1) / 2;

            long total = 0;

            for (int battery : batteries) {
                total += Math.min((long) battery, mid);
            }

            if (total >= mid * n) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }
}
