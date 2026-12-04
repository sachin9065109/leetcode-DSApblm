class Solution {
    public List<String> findHighAccessEmployees(List<List<String>> access_times) {
        Map<String, List<Integer>> map = new HashMap<>();

        for (List<String> entry : access_times) {
            String name = entry.get(0);
            String time = entry.get(1);

            int minutes = Integer.parseInt(time.substring(0, 2)) * 60
                        + Integer.parseInt(time.substring(2, 4));

            map.computeIfAbsent(name, k -> new ArrayList<>()).add(minutes);
        }

        List<String> ans = new ArrayList<>();

        for (String name : map.keySet()) {
            List<Integer> times = map.get(name);
            Collections.sort(times);

            for (int i = 0; i + 2 < times.size(); i++) {
                if (times.get(i + 2) - times.get(i) < 60) {
                    ans.add(name);
                    break;
                }
            }
        }

        return ans;
    }
}