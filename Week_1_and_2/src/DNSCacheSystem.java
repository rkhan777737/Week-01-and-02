import java.util.*;

public class DNSCacheSystem {
    static class DNSEntry {
        String ip;
        long expiryTime;

        DNSEntry(String ip, int ttlSeconds) {
            this.ip = ip;
            this.expiryTime = System.currentTimeMillis() + (ttlSeconds * 1000L);
        }
    }

    private Map<String, DNSEntry> cache = new HashMap<>();

    public String resolve(String domain) {
        DNSEntry entry = cache.get(domain);

        if (entry != null && System.currentTimeMillis() < entry.expiryTime) {
            return "HIT: " + entry.ip;
        }

        // Simulate Upstream Query
        String newIp = "192.168.1." + new Random().nextInt(255);
        cache.put(domain, new DNSEntry(newIp, 2)); // 2 second TTL for demo
        return "MISS/EXPIRED: " + newIp;
    }

    public static void main(String[] args) throws InterruptedException {
        DNSCacheSystem dns = new DNSCacheSystem();
        System.out.println(dns.resolve("google.com")); // Miss
        System.out.println(dns.resolve("google.com")); // Hit

        Thread.sleep(3000); // Wait for TTL to expire
        System.out.println(dns.resolve("google.com")); // Expired
    }
}
