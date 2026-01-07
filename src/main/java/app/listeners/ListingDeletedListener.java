package app.listeners;

import events.EventListener;
import events.listing.ListingDeletedEvent;
import services.BookingService;

/**
 * Event listener that handles listing deletion events.
 */
public class ListingDeletedListener implements EventListener<ListingDeletedEvent> {

    private final BookingService bookingService;

    public ListingDeletedListener(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Override
    public void onEvent(ListingDeletedEvent event) {

        // Deletes bookings belonging to this listing
        bookingService.deleteBookingsForListing(
                event.getListing()
        );
    }
}
