package ratelimiter;

import java.util.HashMap;

public class RateLimiter {

    private final int maxRequests;
    private final HashMap<String, ClientRequestState> requestsPerClient;

    private static final int WINDOW_SIZE_MILLIS = 10_000;

    public RateLimiter(int maxRequests) {
        if (maxRequests <= 0) {
            throw new IllegalArgumentException("maxRequests must be positive");
        }
        this.maxRequests = maxRequests;
        this.requestsPerClient = new HashMap<>();
    }

    public boolean allowRequest(String clientId) {
        long requestTimestamp = System.currentTimeMillis();
        ClientRequestState requestState = requestsPerClient.computeIfAbsent(clientId, k -> new ClientRequestState(0));

        if (requestTimestamp - requestState.getTimeStamp() >= WINDOW_SIZE_MILLIS) {
            requestState.reset();
        }

        if (requestState.getRequestCount() >= maxRequests) {
            return false;
        }

        requestState.incrementRequestCount();
        return true;
    }

}