class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;

        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        Map<Integer, Queue<Integer>> map = new HashMap<>();

        int start = 0;

        for (int i = 1; i <= n; i++) {
            if (i == n || sorted[i] - sorted[i - 1] > limit) {
                Queue<Integer> q = new LinkedList<>();

                for (int j = start; j < i; j++) {
                    q.offer(sorted[j]);
                }

                for (int j = start; j < i; j++) {
                    map.put(sorted[j], q);
                }

                start = i;
            }
        }

        for (int i = 0; i < n; i++) {
            nums[i] = map.get(nums[i]).poll();
        }

        return nums;
    }
}
