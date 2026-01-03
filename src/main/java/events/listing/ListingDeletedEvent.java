package events.listing;

import events.EventType;
import listings.Listing;
import users.User;

public class ListingDeletedEvent extends ListingEvent {

    private final User performingUser;

    public ListingDeletedEvent(Listing listing, User performingUser) {
        super(listing);
        this.performingUser = performingUser;
    }

    public User getPerformingUser() {
        return performingUser;
    }

    @Override
    public EventType getType() {
        return EventType.LISTING_DELETED;
    }
}
