package ratelimiter;

import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Separate less efficient limiter which starts a thread.
 * Not very smart. Better use deferred execution like in the first one.
 */
public class RateLimiterThread {

    private final int maxRequests;
    private final HashMap<String, Integer> requestsPerClient;
    private final Timer timer = new Timer();

    private static final int WINDOW_SIZE_MILLIS = 10_000;

    public RateLimiterThread(int maxRequests) {
        if (maxRequests <= 0) {
            throw new IllegalArgumentException("maxRequests must be positive");
        }
        this.maxRequests = maxRequests;
        this.requestsPerClient = new HashMap<>();
    }

    public synchronized boolean allowRequest(String clientId) {
        int requestCount = requestsPerClient.getOrDefault(clientId, 0);

        if (requestCount == 0) {
            addWindowResetTimer(clientId);
        }

        if (requestCount >= maxRequests) {
            return false;
        }

        requestsPerClient.put(clientId, requestCount + 1);
        return true;
    }

    private void addWindowResetTimer(String clientId) {
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                synchronized (RateLimiterThread.this) {
                    requestsPerClient.remove(clientId);
                }
            }
        }, WINDOW_SIZE_MILLIS);
    }
}
