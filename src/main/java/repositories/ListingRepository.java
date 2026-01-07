package repositories;

import listings.Listing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Repository implementation for managing {@link Listing} entities.
 */
public class ListingRepository implements Repository<Listing> {

    /** Stores listings mapped by their unique listingID. */
    private final Map<String, Listing> listingsByID = new HashMap<>();

    /**
     * Registers a new listing in the repository.
     *
     * @param listing the listing to register
     * @throws IllegalArgumentException if listing or required fields are null or blank
     * @throws IllegalStateException if the listingID is already in use
     */
    @Override
    public void register(Listing listing) {
        if (listing == null) {
            throw new IllegalArgumentException("Listing cannot be null");
        }

        if (listing.getListingID() == null || listing.getListingID().isBlank()) {
            throw new IllegalArgumentException("Listing ID cannot be null or blank");
        }

        if (listing.getLandlord() == null) {
            throw new IllegalArgumentException("Landlord cannot be null");
        }

        if (listingsByID.containsKey(listing.getListingID())) {
            throw new IllegalStateException("ID already in use: " + listing.getListingID());
        }

        listingsByID.put(listing.getListingID(), listing);
    }

    /**
     * Finds a listing by its ID.
     *
     * @param id the unique identifier of the listing
     * @return the listing, or null if not found
     */
    @Override
    public Listing find(String id) {
        return listingsByID.get(id);
    }

    /**
     * Deletes a listing by its ID.
     *
     * @param id the unique identifier of the listing
     * @return the deleted listing, or null if not found
     */
    @Override
    public Listing delete(String id) {
        return listingsByID.remove(id);
    }

    /**
     * Checks if a listing with a given ID exists.
     *
     * @param id the unique identifier to check
     * @return true if listing exists, false otherwise
     */
    @Override
    public boolean isExisting(String id) {
        return listingsByID.containsKey(id);
    }

    /**
     * Returns the total number of listings in the repository.
     *
     * @return the count of listings
     */
    @Override
    public int count() {
        return listingsByID.size();
    }

    /**
     * Deletes all listings from the repository.
     */
    @Override
    public void deleteAll() {
        listingsByID.clear();
    }

    /**
     * Retrieves all listings owned by a specific landlord.
     *
     * @param landlordID the ID of the landlord
     * @return a list of {@link Listing} entities for the landlord
     * @throws IllegalArgumentException if the landlordID is null or blank
     */
    public List<Listing> getListingsByLandlord(String landlordID) {

        if (landlordID == null || landlordID.isBlank()) {
            throw new IllegalArgumentException("Landlord ID cannot be null or blank");
        }

        List<Listing> result = new ArrayList<>();
        for (Listing listing : listingsByID.values()) {
            if (listing.getLandlord().getUserID().equals(landlordID)) {
                result.add(listing);
            }
        }
        return List.copyOf(result);
    }

    /**
     * Retrieves all listings in the repository.
     *
     * @return a list of all {@link Listing} entities
     */
    public List<Listing> getAllListings() {
        return List.copyOf(listingsByID.values());
    }
}
