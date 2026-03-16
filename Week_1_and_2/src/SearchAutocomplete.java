import java.util.*;

public class SearchAutocomplete {
    // Trie Node structure
    static class Node {
        Map<Character, Node> children = new HashMap<>();
        // Stores: Query String -> Number of times searched
        Map<String, Integer> counts = new HashMap<>();
    }

    private Node root = new Node();

    // Adds a query and updates its frequency at every prefix node
    public void addQuery(String query) {
        Node curr = root;
        for (char c : query.toCharArray()) {
            curr.children.putIfAbsent(c, new Node());
            curr = curr.children.get(c);
            // Update frequency map at this prefix level
            curr.counts.put(query, curr.counts.getOrDefault(query, 0) + 1);
        }
    }

    public List<String> suggest(String prefix) {
        Node curr = root;

        // 1. Navigate to the node representing the end of the prefix
        for (char c : prefix.toCharArray()) {
            if (!curr.children.containsKey(c)) {
                return new ArrayList<>(); // Prefix not found
            }
            curr = curr.children.get(c);
        }

        // 2. FIX: Create an effectively final variable for the lambda
        final Node finalNode = curr;

        // 3. Get all queries that passed through this node
        List<String> results = new ArrayList<>(finalNode.counts.keySet());

        // 4. Sort by frequency (highest first) using the finalNode
        results.sort((a, b) -> finalNode.counts.get(b) - finalNode.counts.get(a));

        // 5. Return top 3 results
        return results.size() > 3 ? results.subList(0, 3) : results;
    }

    public static void main(String[] args) {
        SearchAutocomplete sa = new SearchAutocomplete();

        // Adding sample data
        sa.addQuery("java");
        sa.addQuery("java"); // Make "java" the most popular
        sa.addQuery("javascript");
        sa.addQuery("jackson");
        sa.addQuery("java tutorial");

        System.out.println("--- Autocomplete Results ---");
        System.out.println("Suggestions for 'ja': " + sa.suggest("ja"));
        System.out.println("Suggestions for 'javas': " + sa.suggest("javas"));
        System.out.println("Suggestions for 'jack': " + sa.suggest("jack"));
    }
}
