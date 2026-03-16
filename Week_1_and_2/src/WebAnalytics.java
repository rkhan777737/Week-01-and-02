import java.util.*;

public class WebAnalytics {
    private Map<String, Integer> views = new HashMap<>();
    private Map<String, Set<String>> uniqueUsers = new HashMap<>();

    public void logVisit(String url, String userId) {
        views.put(url, views.getOrDefault(url, 0) + 1);
        uniqueUsers.computeIfAbsent(url, k -> new HashSet<>()).add(userId);
    }

    public void showStats() {
        views.forEach((url, count) -> {
            System.out.println(url + " | Views: " + count + " | Uniques: " + uniqueUsers.get(url).size());
        });
    }

    public static void main(String[] args) {
        WebAnalytics stats = new WebAnalytics();
        stats.logVisit("/home", "user1");
        stats.logVisit("/home", "user2");
        stats.logVisit("/home", "user1"); // Repeat user
        stats.logVisit("/shop", "user3");

        stats.showStats();
    }
}
