class Solution {
    public long kSum(int[] nums, int k) {
        long maxSum = 0;

        int n = nums.length;
        long[] a = new long[n];

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                maxSum += nums[i];
            }
            a[i] = Math.abs((long) nums[i]);
        }

        Arrays.sort(a);

        if (k == 1) {
            return maxSum;
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (x, y) -> Long.compare(x[0], y[0])
        );

        pq.offer(new long[]{a[0], 0});

        long subsetSum = 0;

        for (int i = 1; i < k; i++) {
            long[] curr = pq.poll();

            subsetSum = curr[0];
            int index = (int) curr[1];

            if (index + 1 < n) {
                pq.offer(new long[]{
                    subsetSum + a[index + 1], index + 1
                });

                pq.offer(new long[]{
                    subsetSum - a[index] + a[index + 1],
                    index + 1
                });
            }
        }

        return maxSum - subsetSum;
    }
}
