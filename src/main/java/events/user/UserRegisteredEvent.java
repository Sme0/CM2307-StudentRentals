package events.user;

import events.EventType;
import users.User;

/**
 * Event representing the registration of a user.
 */
public class UserRegisteredEvent extends UserEvent {

    /**
     * Constructs a new UserRegisteredEvent.
     * @param user the user that was registered.
     */
    public UserRegisteredEvent(User user) {
        super(user);
    }

    @Override
    public EventType getType() {
        return EventType.USER_CREATED;
    }
}
