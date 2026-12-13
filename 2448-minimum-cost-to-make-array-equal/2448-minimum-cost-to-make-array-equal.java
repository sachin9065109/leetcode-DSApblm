class Solution {
    public long minCost(int[] nums, int[] cost) {
        int n = nums.length;

        long[][] arr = new long[n][2];
        long totalWeight = 0;

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = cost[i];
            totalWeight += cost[i];
        }

        Arrays.sort(arr, (a, b) -> Long.compare(a[0], b[0]));

        long prefix = 0;
        long median = 0;

        for (int i = 0; i < n; i++) {
            prefix += arr[i][1];

            if (prefix * 2 >= totalWeight) {
                median = arr[i][0];
                break;
            }
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            ans += Math.abs(nums[i] - median) * cost[i];
        }

        return ans;
    }
}
