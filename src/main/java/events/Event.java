package events;

import java.time.Instant;

/**
 * Abstract base class for storing data regarding events.
 * Stores the timestamp of the event but requires subclasses to provide detail.
 */
public abstract class Event {

    private final Instant timestamp;

    /**
     * Constructs a new event with the current timestamp.
     */
    protected Event() {
        this.timestamp = Instant.now();
    }

    /**
     * Gets the type of the event.
     *
     * @return the event type
     */
    public abstract EventType getType();

    /**
     * Gets the timestamp when the event was created.
     *
     * @return the event timestamp
     */
    public Instant getTimestamp() {
        return timestamp;
    }
}