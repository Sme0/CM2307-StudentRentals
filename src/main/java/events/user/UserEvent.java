package events.user;

import events.Event;
import events.EventType;
import users.User;

public abstract class UserEvent extends Event {

    private final User user;

    protected UserEvent( User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

}
