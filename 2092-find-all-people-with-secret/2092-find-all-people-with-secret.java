class Solution {
    public List<Integer> findAllPeople(int n, int[][] meetings, int firstPerson) {
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[2], b[2]));

        boolean[] knows = new boolean[n];
        knows[0] = true;
        knows[firstPerson] = true;

        int[] parent = new int[n];
        int[] size = new int[n];

        int i = 0;

        while (i < meetings.length) {
            int time = meetings[i][2];
            int j = i;

            List<Integer> people = new ArrayList<>();

            while (j < meetings.length && meetings[j][2] == time) {
                int x = meetings[j][0];
                int y = meetings[j][1];

                people.add(x);
                people.add(y);

                j++;
            }

            for (int person : people) {
                parent[person] = person;
                size[person] = 1;
            }

            j = i;

            while (j < meetings.length && meetings[j][2] == time) {
                union(meetings[j][0], meetings[j][1], parent, size);
                j++;
            }

            Set<Integer> secretRoots = new HashSet<>();

            for (int person : people) {
                if (knows[person]) {
                    secretRoots.add(find(person, parent));
                }
            }

            for (int person : people) {
                if (secretRoots.contains(find(person, parent))) {
                    knows[person] = true;
                }
            }

            i = j;
        }

        List<Integer> answer = new ArrayList<>();

        for (int person = 0; person < n; person++) {
            if (knows[person]) {
                answer.add(person);
            }
        }

        return answer;
    }

    private int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }

    private void union(int a, int b, int[] parent, int[] size) {
        int pa = find(a, parent);
        int pb = find(b, parent);

        if (pa == pb) {
            return;
        }

        if (size[pa] < size[pb]) {
            int temp = pa;
            pa = pb;
            pb = temp;
        }

        parent[pb] = pa;
        size[pa] += size[pb];
    }
}
