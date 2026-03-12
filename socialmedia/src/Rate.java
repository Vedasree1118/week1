import java.util.*;
import java.util.concurrent.*;

class TokenBucket {

    int tokens;
    int maxTokens;
    long lastRefill;
    int refillRate;

    TokenBucket(int maxTokens, int refillRate) {
        this.tokens = maxTokens;
        this.maxTokens = maxTokens;
        this.refillRate = refillRate;
        this.lastRefill = System.currentTimeMillis();
    }

    synchronized boolean allowRequest() {

        refill();

        if (tokens > 0) {
            tokens--;
            return true;
        }

        return false;
    }

    private void refill() {

        long now = System.currentTimeMillis();
        long elapsed = (now - lastRefill) / 1000;

        int refill = (int) (elapsed * refillRate);

        tokens = Math.min(maxTokens, tokens + refill);
        lastRefill = now;
    }
}

class RateLimiter {

    Map<String, TokenBucket> clients = new ConcurrentHashMap<>();

    public boolean checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(1000, 1000 / 3600));

        return clients.get(clientId).allowRequest();
    }
}