package events.user;

import events.EventType;
import users.User;

public class UserRegisteredEvent extends UserEvent {

    public UserRegisteredEvent(User user) {
        super(user);
    }

    @Override
    public EventType getType() {
        return EventType.USER_CREATED;
    }
}
