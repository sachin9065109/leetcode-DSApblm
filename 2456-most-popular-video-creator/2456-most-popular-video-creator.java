class Solution {
    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {

        Map<String, Long> popularity = new HashMap<>();
        Map<String, Integer> maxViews = new HashMap<>();
        Map<String, String> bestVideo = new HashMap<>();

        long maxPopularity = 0;

        for (int i = 0; i < creators.length; i++) {
            String creator = creators[i];

            popularity.put(creator,
                popularity.getOrDefault(creator, 0L) + views[i]);

            if (!maxViews.containsKey(creator) ||
                views[i] > maxViews.get(creator) ||
                (views[i] == maxViews.get(creator) &&
                 ids[i].compareTo(bestVideo.get(creator)) < 0)) {

                maxViews.put(creator, views[i]);
                bestVideo.put(creator, ids[i]);
            }
        }

        for (long value : popularity.values()) {
            maxPopularity = Math.max(maxPopularity, value);
        }

        List<List<String>> ans = new ArrayList<>();

        for (String creator : popularity.keySet()) {
            if (popularity.get(creator) == maxPopularity) {
                ans.add(Arrays.asList(creator, bestVideo.get(creator)));
            }
        }

        return ans;
    }
}
