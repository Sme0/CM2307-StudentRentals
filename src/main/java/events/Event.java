package events;

import java.time.Instant;

public abstract class Event {

    private final Instant timestamp;

    protected Event() {
        this.timestamp = Instant.now();
    }

    public abstract EventType getType();

    public Instant getTimestamp() {
        return timestamp;
    }
}