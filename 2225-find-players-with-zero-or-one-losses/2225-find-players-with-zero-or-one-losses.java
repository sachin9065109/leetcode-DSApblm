class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
        int[] losses = new int[100001];
        boolean[] played = new boolean[100001];

        for (int[] match : matches) {
            int winner = match[0];
            int loser = match[1];

            played[winner] = true;
            played[loser] = true;

            losses[loser]++;
        }

        List<Integer> noLoss = new ArrayList<>();
        List<Integer> oneLoss = new ArrayList<>();

        for (int i = 1; i <= 100000; i++) {
            if (played[i]) {
                if (losses[i] == 0) {
                    noLoss.add(i);
                } else if (losses[i] == 1) {
                    oneLoss.add(i);
                }
            }
        }

        List<List<Integer>> ans = new ArrayList<>();
        ans.add(noLoss);
        ans.add(oneLoss);

        return ans;
    }
}