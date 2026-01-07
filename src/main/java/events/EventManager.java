package events;

import java.util.*;

/**
 * Manages event listeners and event publishing.
 * Allows subscribing and subscribing listeners for specific events,
 * and publishing events to all registered listeners of the specific type.
 */
public class EventManager {

    /**
     * Maps each event type to a set of listeners subscribed to that type.
     */
    private final Map<EventType, Set<EventListener<? extends Event>>> listeners = new HashMap<>();

    /**
     * Subscribes an {@link EventListener} to a specific {@link EventType}.
     *
     * @param eventListener the listener to subscribe
     * @param type the {@link EventType} to subscribe to
     * @param <T> the type of {@link Event}
     */
    public <T extends Event> void subscribe(EventListener<T> eventListener, EventType type) {
        listeners.computeIfAbsent(type, k -> new HashSet<>()).add(eventListener);
    }

    /**
     * Unsubscribes a {@link EventListener} from a specific {@link EventType}.
     *
     * @param eventListener the listener to unsubscribe
     * @param type the {@link EventType} to unsubscribe from
     * @param <T> the type of event
     */
    public <T extends Event> void unsubscribe(EventListener<T> eventListener, EventType type) {
        Set<EventListener<? extends Event>> set = listeners.get(type);
        if (set != null) {
            set.remove(eventListener);
        }
    }

    /**
     * Publishes an event to all {@link EventListener} subscribed to its {@link EventType}.
     * @param event the event to publish
     */
    public void publish(Event event) {
        Set<EventListener<? extends Event>> listenersForType = listeners.get(event.getType());

        if (listenersForType != null) {
            for (EventListener<? extends Event> listener : listenersForType) {
                notifyListener(listener, event);
            }
        }
    }

    /**
     * Notifies a single listener of an event.
     * Uses an unchecked cast to call the listener with the correct {@link EventType}
     * @param eventListener the listener to notify
     * @param event the event to deliver
     * @param <T> the type of event
     */
    @SuppressWarnings("unchecked")
    private <T extends Event> void notifyListener(
            EventListener<T> eventListener,
            Event event
    ) {
        eventListener.onEvent((T) event);
    }
}
