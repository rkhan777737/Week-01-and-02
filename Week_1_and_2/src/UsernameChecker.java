import java.util.*;

public class UsernameChecker {
    private Set<String> takenUsernames = new HashSet<>();
    private Map<String, Integer> attemptCounts = new HashMap<>();

    public void register(String username) {
        takenUsernames.add(username.toLowerCase());
    }

    public boolean isAvailable(String username) {
        String lower = username.toLowerCase();
        attemptCounts.put(lower, attemptCounts.getOrDefault(lower, 0) + 1);
        return !takenUsernames.contains(lower);
    }

    public List<String> suggest(String username) {
        List<String> suggestions = new ArrayList<>();
        int i = 1;
        while (suggestions.size() < 3) {
            String candidate = username + i;
            if (!takenUsernames.contains(candidate)) {
                suggestions.add(candidate);
            }
            i++;
        }
        return suggestions;
    }

    public static void main(String[] args) {
        UsernameChecker sys = new UsernameChecker();
        sys.register("john_doe");

        System.out.println("Checking 'john_doe': " + sys.isAvailable("john_doe"));
        System.out.println("Suggestions: " + sys.suggest("john_doe"));
        System.out.println("Most attempted: " + sys.attemptCounts);
    }
}