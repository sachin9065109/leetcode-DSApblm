class Solution {
    public int[] sortJumbled(int[] mapping, int[] nums) {
        Integer[] arr = new Integer[nums.length];

        for (int i = 0; i < nums.length; i++) {
            arr[i] = i;
        }

        Arrays.sort(arr, (a, b) -> {
            long x = getMappedValue(nums[a], mapping);
            long y = getMappedValue(nums[b], mapping);
            return Long.compare(x, y);
        });

        int[] ans = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[arr[i]];
        }

        return ans;
    }

    private long getMappedValue(int num, int[] mapping) {
        if (num == 0) {
            return mapping[0];
        }

        long result = 0;
        long place = 1;

        while (num > 0) {
            int digit = num % 10;
            result += mapping[digit] * place;
            place *= 10;
            num /= 10;
        }

        return result;
    }
}