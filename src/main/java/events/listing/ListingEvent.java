package events.listing;

import events.Event;
import listings.Listing;

/**
 * Abstract base class for listing-related events.
 * Associates an event with a specific {@link Listing} instance.
 */
public abstract class ListingEvent extends Event {

    private final Listing listing;

    /**
     * Constructs a new ListingEvent for the specified {@link Listing}.
     *
     * @param listing the {@link Listing} associated with this event
     */
    protected ListingEvent(Listing listing) {
        this.listing = listing;
    }

    /**
     * Gets the {@link Listing} associated with this event.
     *
     * @return the associated {@link Listing}
     */
    public Listing getListing() {
        return listing;
    }
}
