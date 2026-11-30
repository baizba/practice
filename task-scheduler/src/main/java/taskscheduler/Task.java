package taskscheduler;

import java.util.Objects;

public class Task {

    private final Runnable action;
    private final long delay;
    private final long createdAt;

    public Task(Runnable action, long delay) {
        Objects.requireNonNull(action);
        if (delay < 0)
            throw new IllegalArgumentException("Delay must be non-negative");
        this.createdAt = System.currentTimeMillis();
        this.action = action;
        this.delay = delay;
    }

    public void execute() {
        action.run();
    }

    public boolean isDue(long timestamp) {
        if (timestamp < 0)
            throw new IllegalArgumentException("Timestamp must be non-negative");
        return timestamp - createdAt >= delay;
    }

    public long getExecutionTimestamp() {
        return createdAt + delay;
    }
}
