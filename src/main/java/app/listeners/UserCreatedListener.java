package app.listeners;

import events.EventListener;
import events.user.UserRegisteredEvent;
import users.User;

public class UserCreatedListener implements EventListener<UserRegisteredEvent> {

    @Override
    public void onEvent(UserRegisteredEvent event) {

        User user = event.getUser();

        System.out.println("\nWelcome to StudentRentals!\n" +
                "Your account has been created successfully!\n\n" +
                "Name: " + user.getFullName() + "\n" +
                "Email: " + user.getEmailAddress() + "\n" +
                "Role: " + user.getRole().toString() + "\n");
    }
}
