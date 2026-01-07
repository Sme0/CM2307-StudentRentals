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
import java.util.Objects;

/**
 * Service class responsible for managing listing-related operations.
 * Primarily interacts with ListingRepository for data, but also publishes events to EventManager.
 */
public class ListingService {

    private final EventManager eventManager;
    private final IDGenerator idGenerator;
    private final ListingRepository listingRepository;

    /**
     * Constructs a ListingService instance with its dependencies.
     *
     * @param listingRepository the repository for listings
     * @param eventManager the event manager for publishing events
     * @param idGenerator generates unique UUIDs
     */
    public ListingService(ListingRepository listingRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.listingRepository = listingRepository;
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;
    }

    /**
     * Creates and registers a new {@link Listing} for the specified landlord.
     * Publishes a ListingRegisteredEvent upon successful creation.
     *
     * @param landlord the landlord user creating the listing
     * @param title the title of the listing
     * @param address the address of the listing
     * @param pricePerDay the price per day for the listing
     * @param maxGuests the maximum number of guests allowed
     * @param minStayDays the minimum stay duration in days
     * @param maxStayDays the maximum stay duration in days
     * @return the created Listing
     * @throws IllegalArgumentException if the landlord is not a valid Landlord
     * @throws IllegalStateException if the generated listing ID already exists
     */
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

        String listingID = idGenerator.generateListingID();
        if (listingRepository.isExisting(listingID)) {
            throw new IllegalStateException("Generated listing ID already exists: " + listingID);
        }

        Listing listing = new Listing.Builder()
                .listingID(listingID)
                .landlord(landlord)
                .title(title)
                .address(address)
                .pricePerDay(Math.round(pricePerDay * 100.0) / 100.0)
                .maxGuests(maxGuests)
                .minStayDays(minStayDays)
                .maxStayDays(maxStayDays)
                .build();

        listingRepository.register(listing);
        eventManager.publish(new ListingRegisteredEvent(listing));

        return listing;
    }

    /**
     * Retrieves all listings owned by the specified landlord.
     *
     * @param landlord the landlord user
     * @return a list of listings owned by the landlord
     */
    public List<Listing> getListingsByLandlord(User landlord) {
        return listingRepository.getListingsByLandlord(landlord.getUserID());
    }

    /**
     * Searches for listings using the provided {@link ListingSearcher}.
     *
     * @param searcher the ListingSearcher to apply filtering criteria
     * @return a list of listings matching the filtering criteria
     * @throws IllegalArgumentException if the searcher is null
     */
    public List<Listing> searchListings(ListingSearcher searcher) {
        if (searcher == null) {
            throw new IllegalArgumentException("Searcher must not be null");
        }

        List<Listing> allListings = new ArrayList<>(listingRepository.getAllListings());
        return searcher.search(allListings);
    }

    /**
     * Deletes a listing if the performing user is authorized.
     * Publishes a ListingDeletedEvent upon successful deletion.
     *
     * @param listing the listing to delete
     * @param performingUser the user performing the deletion
     * @return the deleted Listing
     * @throws ListingNotFoundException if the listing does not exist
     * @throws PermissionDeniedException if the user is not authorized to delete the listing
     */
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

    /**
     * Deletes all listings owned by the specified user.
     * Publishes a ListingDeletedEvent for each deleted listing.
     *
     * @param user the user whose listings are to be deleted
     */
    public void deleteListingsForUser(User user) {
        for (Listing listing : listingRepository.getListingsByLandlord(user.getUserID())) {
            listingRepository.delete(listing.getListingID());
            eventManager.publish(new ListingDeletedEvent(listing, null));
        }
    }

}
