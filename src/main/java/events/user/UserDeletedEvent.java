package events.user;

import events.EventType;
import users.User;

public class UserDeletedEvent extends UserEvent {

    private final User performingUser;

    public UserDeletedEvent(User user, User performingUser) {
        super(user);
        this.performingUser = performingUser;
    }

    public User getPerformingUser() {
        return performingUser;
    }

    @Override
    public EventType getType() {
        return EventType.USER_DELETED;
    }
}
