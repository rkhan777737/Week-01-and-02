import java.util.*;

public class MultiLevelCache {
    // L1 Cache with LRU Eviction
    private LinkedHashMap<String, String> l1Cache = new LinkedHashMap<>(10, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry eldest) {
            return size() > 3; // Keep only 3 items for demo
        }
    };

    private Map<String, String> l3Database = new HashMap<>();

    public MultiLevelCache() {
        l3Database.put("vid_1", "Intro to Java");
        l3Database.put("vid_2", "Hash Tables Deep Dive");
        l3Database.put("vid_3", "System Design 101");
        l3Database.put("vid_4", "Spring Boot Basics");
    }

    public String getVideo(String id) {
        if (l1Cache.containsKey(id)) {
            return "L1 HIT: " + l1Cache.get(id);
        }

        // Simulate DB Fetch
        String data = l3Database.get(id);
        if (data != null) {
            l1Cache.put(id, data);
            return "L3 HIT (Promoted to L1): " + data;
        }
        return "Not Found";
    }

    public static void main(String[] args) {
        MultiLevelCache cache = new MultiLevelCache();
        System.out.println(cache.getVideo("vid_1")); // L3
        System.out.println(cache.getVideo("vid_1")); // L1
        System.out.println(cache.getVideo("vid_2"));
        System.out.println(cache.getVideo("vid_3"));
        System.out.println(cache.getVideo("vid_4")); // Evicts vid_1 from L1
        System.out.println(cache.getVideo("vid_1")); // Back to L3
    }
}
