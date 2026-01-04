package app.listeners;

import events.EventListener;
import events.listing.ListingDeletedEvent;
import services.BookingService;

public class ListingDeletedListener implements EventListener<ListingDeletedEvent> {

    private final BookingService bookingService;

    public ListingDeletedListener(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Override
    public void onEvent(ListingDeletedEvent event) {
        bookingService.deleteBookingsForListing(
                event.getListing().getListingID()
        );
    }
}
