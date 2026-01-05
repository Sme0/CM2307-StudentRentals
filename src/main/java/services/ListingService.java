package services;

import app.IDGenerator;
import events.EventManager;
import events.listing.ListingDeletedEvent;
import events.listing.ListingRegisteredEvent;
import exceptions.ListingNotFoundException;
import exceptions.PermissionDeniedException;
import listings.Address;
import listings.Listing;
import listings.filtering.ListingSearcher;
import repositories.ListingRepository;
import users.Landlord;
import users.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ListingService {

    private final EventManager eventManager;
    private final IDGenerator idGenerator;
    private final ListingRepository listingRepository;

    public ListingService(ListingRepository listingRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.listingRepository = listingRepository;
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;
    }

    public Listing createListing(
            User landlord,
            String title,
            Address address,
            double pricePerDay,
            int maxGuests,
            int minStayDays,
            int maxStayDays
    ) {
        if (!(landlord instanceof Landlord)) {
            throw new IllegalArgumentException("Not a valid landlord");
        }

        String listingID = idGenerator.nextListingID();
        if (listingRepository.isExisting(listingID)) {
            throw new IllegalStateException("Generated listing ID already exists: " + listingID);
        }

        Listing listing = new Listing.Builder()
                .listingID(listingID)
                .landlord((Landlord) landlord)
                .title(title)
                .address(address)
                .pricePerDay(pricePerDay)
                .maxGuests(maxGuests)
                .minStayDays(minStayDays)
                .maxStayDays(maxStayDays)
                .build();

        listingRepository.register(listing);
        eventManager.publish(new ListingRegisteredEvent(listing));

        return listing;
    }

    public Map<String, Listing> getListingsByLandlord(User landlord) {
        return listingRepository.getListingsByLandlord(landlord.getUserID());
    }

    public List<Listing> searchListings(ListingSearcher searcher) {
        if (searcher == null) {
            throw new IllegalArgumentException("Searcher must not be null");
        }

        List<Listing> allListings = new ArrayList<>(listingRepository.getAllListings().values());
        return searcher.search(allListings);
    }

    public Listing deleteListing(Listing listing, User performingUser) {

        if (!listingRepository.isExisting(listing.getListingID())) {
            throw new ListingNotFoundException(listing.getListingID());
        }

        if(!Objects.equals(performingUser, listing.getLandlord()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to delete listing: " + performingUser.getUserID());
        }

        listingRepository.delete(listing.getListingID());
        eventManager.publish(new ListingDeletedEvent(listing, performingUser));
        return listing;
    }

    public void deleteListingsForUser(User user) {
        for (Listing listing : listingRepository.getListingsByLandlord(user.getUserID()).values()) {
            listingRepository.delete(listing.getListingID());
            eventManager.publish(new ListingDeletedEvent(listing, null));
        }
    }

}
