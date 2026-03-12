import java.util.*;

class TrieNode {

    Map<Character, TrieNode> children = new HashMap<>();
    boolean isWord = false;
}

class Autocomplete {

    TrieNode root = new TrieNode();
    Map<String, Integer> freq = new HashMap<>();

    public void addQuery(String query) {

        freq.put(query, freq.getOrDefault(query, 0) + 1);

        TrieNode node = root;

        for (char c : query.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }

        node.isWord = true;
    }

    public List<String> search(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c))
                return new ArrayList<>();
            node = node.children.get(c);
        }

        List<String> results = new ArrayList<>();
        dfs(node, prefix, results);

        results.sort((a, b) -> freq.get(b) - freq.get(a));

        return results.subList(0, Math.min(10, results.size()));
    }

    private void dfs(TrieNode node, String word, List<String> results) {

        if (node.isWord)
            results.add(word);

        for (var e : node.children.entrySet()) {
            dfs(e.getValue(), word + e.getKey(), results);
        }
    }
}
