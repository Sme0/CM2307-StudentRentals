package events.listing;

import events.Event;
import listings.Listing;

public abstract class ListingEvent extends Event {

    private final Listing listing;

    protected ListingEvent(Listing listing) {
        this.listing = listing;
    }

    public Listing getListing() {
        return listing;
    }
}
