import java.util.concurrent.ConcurrentHashMap;

public class RateLimiter {
    static class TokenBucket {
        long lastRefillTime;
        long tokens;
        final long maxTokens = 5; // Small limit for testing
        final long refillRatePerSec = 1;

        TokenBucket() {
            this.tokens = maxTokens;
            this.lastRefillTime = System.currentTimeMillis();
        }

        synchronized boolean allow() {
            long now = System.currentTimeMillis();
            // Refill tokens based on time elapsed
            long refill = (now - lastRefillTime) / 1000 * refillRatePerSec;
            tokens = Math.min(maxTokens, tokens + refill);
            if (refill > 0) lastRefillTime = now;

            if (tokens > 0) {
                tokens--;
                return true;
            }
            return false;
        }
    }

    private static ConcurrentHashMap<String, TokenBucket> clients = new ConcurrentHashMap<>();

    public static void request(String clientId) {
        clients.putIfAbsent(clientId, new TokenBucket());
        if (clients.get(clientId).allow()) {
            System.out.println("Client " + clientId + ": Request Processed");
        } else {
            System.out.println("Client " + clientId + ": 429 Too Many Requests");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        for(int i=0; i<7; i++) request("user_1");
        System.out.println("Waiting 2 seconds for refill...");
        Thread.sleep(2000);
        request("user_1");
    }
}