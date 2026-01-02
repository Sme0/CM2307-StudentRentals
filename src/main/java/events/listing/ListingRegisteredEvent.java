package events.listing;

import events.EventType;
import listings.Listing;

public class ListingRegisteredEvent extends ListingEvent {

    public ListingRegisteredEvent(Listing listing) {
        super(listing);
    }

    @Override
    public EventType getType() {
        return EventType.LISTING_CREATED;
    }
}
