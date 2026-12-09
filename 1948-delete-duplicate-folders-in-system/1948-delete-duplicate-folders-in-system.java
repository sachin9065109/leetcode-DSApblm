class Solution {
    static class Node {
        Map<String, Node> children = new HashMap<>();
        String name;
        String signature = "";
        boolean deleted;

        Node(String name) {
            this.name = name;
        }
    }

    Map<String, Integer> count = new HashMap<>();

    private String serialize(Node node) {
        if (node.children.isEmpty()) {
            node.signature = "";
            return "";
        }

        List<String> keys = new ArrayList<>(node.children.keySet());
        Collections.sort(keys);

        StringBuilder sb = new StringBuilder();

        for (String key : keys) {
            sb.append("(")
              .append(key)
              .append(serialize(node.children.get(key)))
              .append(")");
        }

        node.signature = sb.toString();
        count.put(node.signature, count.getOrDefault(node.signature, 0) + 1);

        return node.signature;
    }

    private void markDeleted(Node node) {
        if (!node.signature.isEmpty() &&
            count.get(node.signature) > 1) {
            node.deleted = true;
            return;
        }

        for (Node child : node.children.values()) {
            markDeleted(child);
        }
    }

    private void collect(Node node, List<String> path,
                         List<List<String>> ans) {
        for (Node child : node.children.values()) {
            if (child.deleted) {
                continue;
            }

            path.add(child.name);
            ans.add(new ArrayList<>(path));

            collect(child, path, ans);
            path.remove(path.size() - 1);
        }
    }

    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Node root = new Node("");

        for (List<String> path : paths) {
            Node curr = root;

            for (String folder : path) {
                curr.children.putIfAbsent(folder, new Node(folder));
                curr = curr.children.get(folder);
            }
        }

        serialize(root);

        for (Node child : root.children.values()) {
            markDeleted(child);
        }

        List<List<String>> ans = new ArrayList<>();
        collect(root, new ArrayList<>(), ans);

        return ans;
    }
}