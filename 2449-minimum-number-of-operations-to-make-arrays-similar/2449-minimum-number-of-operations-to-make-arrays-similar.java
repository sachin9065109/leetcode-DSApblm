class Solution {
    public long makeSimilar(int[] nums, int[] target) {
        int n = nums.length;

        int[] even1 = new int[n];
        int[] odd1 = new int[n];
        int[] even2 = new int[n];
        int[] odd2 = new int[n];

        int e1 = 0, o1 = 0, e2 = 0, o2 = 0;

        for (int x : nums) {
            if (x % 2 == 0) {
                even1[e1++] = x;
            } else {
                odd1[o1++] = x;
            }
        }

        for (int x : target) {
            if (x % 2 == 0) {
                even2[e2++] = x;
            } else {
                odd2[o2++] = x;
            }
        }

        Arrays.sort(even1, 0, e1);
        Arrays.sort(even2, 0, e2);
        Arrays.sort(odd1, 0, o1);
        Arrays.sort(odd2, 0, o2);

        long operations = 0;

        for (int i = 0; i < e1; i++) {
            operations += Math.abs(even1[i] - even2[i]) / 2;
        }

        for (int i = 0; i < o1; i++) {
            operations += Math.abs(odd1[i] - odd2[i]) / 2;
        }

        return operations / 2;
    }
}
