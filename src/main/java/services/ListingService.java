package services;

import app.IDGenerator;
import bookings.Booking;
import events.EventManager;
import events.listing.ListingDeletedEvent;
import events.listing.ListingRegisteredEvent;
import exceptions.ListingNotFoundException;
import exceptions.PermissionDeniedException;
import listings.Address;
import listings.Listing;
import listings.filtering.ListingSearcher;
import repositories.BookingRepository;
import repositories.ListingRepository;
import users.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ListingService {

    private final EventManager eventManager;
    private final IDGenerator idGenerator;
    private final ListingRepository listingRepository;
    private final BookingRepository bookingRepository;

    public ListingService(ListingRepository listingRepository, BookingRepository bookingRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.listingRepository = listingRepository;
        this.bookingRepository = bookingRepository;
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;
    }

    public Listing createListing(
            String landlordID,
            String title,
            Address address,
            double pricePerDay,
            int maxGuests,
            int minStayDays,
            int maxStayDays
    ) {
        if (landlordID == null || landlordID.isBlank()) {
            throw new IllegalArgumentException("Landlord ID must not be null or blank");
        }

        String listingID = idGenerator.nextListingID();
        if (listingRepository.isExisting(listingID)) {
            throw new IllegalStateException("Generated listing ID already exists: " + listingID);
        }

        Listing listing = new Listing.Builder()
                .listingID(listingID)
                .landlordID(landlordID)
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

    public Listing getListing(String listingID) {
        Listing listing = listingRepository.find(listingID);
        if (listing == null) {
            throw new ListingNotFoundException(listingID);
        }
        return listing;
    }

    public Map<String, Listing> getListingsByLandlord(String landlordID) {
        return listingRepository.getListingsByLandlord(landlordID);
    }

    public List<Listing> searchListings(ListingSearcher searcher) {
        if (searcher == null) {
            throw new IllegalArgumentException("Searcher must not be null");
        }

        List<Listing> allListings = new ArrayList<>(listingRepository.getAllListings().values());
        return searcher.search(allListings);
    }

    public Listing deleteListing(String listingID, User performingUser) {

        Listing removed = listingRepository.find(listingID);

        if (removed == null) {
            throw new ListingNotFoundException(listingID);
        }

        if(!Objects.equals(performingUser.getUserID(), removed.getLandlordID()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to delete listing: " + performingUser.getUserID());
        }

        listingRepository.delete(listingID);
        eventManager.publish(new ListingDeletedEvent(removed, performingUser));
        return removed;
    }

    public void deleteListingsForUser(String userID) {
        for (Listing listing : listingRepository.getListingsByLandlord(userID).values()) {
            listingRepository.delete(listing.getListingID());
            eventManager.publish(new ListingDeletedEvent(listing, null));
        }
    }

}
