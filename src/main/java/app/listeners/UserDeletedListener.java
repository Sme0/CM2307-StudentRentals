package app.listeners;

import events.EventListener;
import events.user.UserDeletedEvent;
import services.BookingService;
import services.ListingService;
import users.User;

public class UserDeletedListener implements EventListener<UserDeletedEvent> {

    private final ListingService listingService;
    private final BookingService bookingService;

    public  UserDeletedListener(ListingService listingService, BookingService bookingService) {
        this.listingService = listingService;
        this.bookingService = bookingService;
    }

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

        listingService.deleteListingsForUser(deletedUser.getUserID());
        bookingService.deleteBookingsForUser(deletedUser.getUserID());
    }
}
