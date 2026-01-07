package events.listing;

import events.EventType;
import listings.Listing;

/**
 * Event representing the registration of a listing.
 */
public class ListingRegisteredEvent extends ListingEvent {

    /**
     * Constructs a new ListingRegisteredEvent.
     *
     * @param listing the listing that was registered
     */
    public ListingRegisteredEvent(Listing listing) {
        super(listing);
    }

    @Override
    public EventType getType() {
        return EventType.LISTING_CREATED;
    }
}
