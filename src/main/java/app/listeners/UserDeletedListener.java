package app.listeners;

import events.EventListener;
import events.user.UserDeletedEvent;
import users.User;

public class UserDeletedListener implements EventListener<UserDeletedEvent> {

    @Override
    public void onEvent(UserDeletedEvent event) {

        User deletedUser = event.getUser();

        if (deletedUser == event.getPerformingUser()) {
            System.out.println("\nAccount Deleted!\n" +
                    "Your account has been removed from the system.\n\n" +
                    "Email: " + deletedUser.getEmailAddress() + "\n" +
                    "Role: " + deletedUser.getRole().toString() + "\n"
            );
        } else {
            System.out.println("\nUser Account Deleted!\n" +
                    "Name: " + deletedUser.getFullName() + "\n" +
                    "Email: " + deletedUser.getEmailAddress() + "\n" +
                    "Role: " + deletedUser.getRole().toString() + "\n"
            );
        }
    }
}
