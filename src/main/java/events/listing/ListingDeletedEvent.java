package events.listing;

import events.EventType;
import listings.Listing;
import users.User;

/**
 * Event representing the deletion of a listing.
 */
public class ListingDeletedEvent extends ListingEvent {

    private final User performingUser;

    /**
     * Constructs a new ListingDeletedEvent.
     *
     * @param listing the listing that was deleted
     * @param performingUser the user who performed the deletion
     */
    public ListingDeletedEvent(Listing listing, User performingUser) {
        super(listing);
        this.performingUser = performingUser;
    }

    /**
     * Returns the user who performed the deletion
     *
     * @return the performing user
     */
    public User getPerformingUser() {
        return performingUser;
    }

    @Override
    public EventType getType() {
        return EventType.LISTING_DELETED;
    }
}
