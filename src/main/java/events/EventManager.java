package events;

import java.util.*;

public class EventManager {

    private final Map<EventType, Set<EventListener<? extends Event>>> listeners = new HashMap<>();

    public <T extends Event> void subscribe(EventListener<T> eventListener, EventType type) {
        listeners.computeIfAbsent(type, k -> new HashSet<>()).add(eventListener);
    }

    public <T extends Event> void unsubscribe(EventListener<T> eventListener, EventType type) {
        Set<EventListener<? extends Event>> set = listeners.get(type);
        if (set != null) {
            set.remove(eventListener);
        }
    }

    public void publish(Event event) {
        Set<EventListener<? extends Event>> listenersForType = listeners.get(event.getType());

        if (listenersForType != null) {
            for (EventListener<? extends Event> listener : listenersForType) {
                notifyListener(listener, event);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends Event> void notifyListener(
            EventListener<T> eventListener,
            Event event
    ) {
        eventListener.onEvent((T) event);
    }
}
