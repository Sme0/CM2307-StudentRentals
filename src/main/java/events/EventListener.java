package events;

/**
 * Listeners interface for handling events of a specific type.
 * @param <T> the type of {@link Event} to listen for.
 */
public interface EventListener<T extends Event> {
    /**
     * Called when an event of type {@code T} occurs.
     *
     * @param event the event instance
     */
    void onEvent(T event);
}
