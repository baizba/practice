package ratelimiter;

public class ClientRequestState {

    private int requestCount;
    private long timeStamp;

    public ClientRequestState(int requestCount) {
        if (requestCount < 0) {
            throw new IllegalArgumentException("requestCount must be non-negative");
        }
        this.requestCount = requestCount;
        this.timeStamp = System.currentTimeMillis();
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void incrementRequestCount() {
        requestCount++;
    }

    public int getRequestCount() {
        return requestCount;
    }

    public void reset() {
        requestCount = 0;
        timeStamp = System.currentTimeMillis();
    }
}
