class Solution {
    public int[] recoverArray(int[] nums) {
        int m = nums.length;
        int n = m / 2;

        Arrays.sort(nums);

        for (int i = 1; i < m; i++) {
            int diff = nums[i] - nums[0];

            if (diff <= 0 || diff % 2 != 0) {
                continue;
            }

            int k = diff / 2;

            Map<Integer, Integer> freq = new HashMap<>();
            for (int num : nums) {
                freq.put(num, freq.getOrDefault(num, 0) + 1);
            }

            int[] ans = new int[n];
            int idx = 0;
            boolean possible = true;

            for (int num : nums) {
                if (freq.getOrDefault(num, 0) == 0) {
                    continue;
                }

                int higher = num + 2 * k;

                if (freq.getOrDefault(higher, 0) == 0) {
                    possible = false;
                    break;
                }

                ans[idx++] = num + k;

                freq.put(num, freq.get(num) - 1);
                freq.put(higher, freq.get(higher) - 1);
            }

            if (possible && idx == n) {
                return ans;
            }
        }

        return new int[0];
    }
}