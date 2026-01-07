package events.user;

import events.Event;
import users.User;

/**
 * Abstract base class for user-related events.
 * Associates an event with a specific {@link User} instance.
 */
public abstract class UserEvent extends Event {

    private final User user;

    /**
     * Constructs a new UserEvent for the specified user.
     *
     * @param user the {@link User} associated with this event
     */
    protected UserEvent( User user) {
        this.user = user;
    }

    /**
     * Gets the {@link User} associated with this event.
     *
     * @return the associated {@link User}
     */
    public User getUser() {
        return user;
    }

}
