package app.listeners;

import events.EventListener;
import events.user.UserDeletedEvent;
import services.BookingService;
import services.ListingService;
import users.User;

/**
 * Event listener that handles user deletion events.
 */
public class UserDeletedListener implements EventListener<UserDeletedEvent> {

    private final ListingService listingService;
    private final BookingService bookingService;

    public  UserDeletedListener(ListingService listingService, BookingService bookingService) {
        this.listingService = listingService;
        this.bookingService = bookingService;
    }

    @Override
    public void onEvent(UserDeletedEvent event) {

        // Deletes listings and bookings belonging to the user
        User deletedUser = event.getUser();
        listingService.deleteListingsForUser(deletedUser);
        bookingService.deleteBookingsForUser(deletedUser);
    }
}
