package events.user;

import events.EventType;
import users.User;

/**
 * Event representing the deletion of a user.
 */
public class UserDeletedEvent extends UserEvent {

    private final User performingUser;

    /**
     * Constructs a new UserDeletedEvent.
     *
     * @param user the user that was deleted.
     * @param performingUser the user who performed the deletion.
     */
    public UserDeletedEvent(User user, User performingUser) {
        super(user);
        this.performingUser = performingUser;
    }

    /**
     * Returns the user who performed the deletion.
     *
     * @return the performing user
     */
    public User getPerformingUser() {
        return performingUser;
    }

    @Override
    public EventType getType() {
        return EventType.USER_DELETED;
    }
}
