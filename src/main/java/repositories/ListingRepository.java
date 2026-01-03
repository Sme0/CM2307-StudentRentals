package repositories;

import listings.Listing;

import java.util.HashMap;
import java.util.Map;

public class ListingRepository implements Repository<Listing> {

    private final Map<String, Listing> listingsByID = new HashMap<>();

    @Override
    public void register(Listing listing) {
        if (listing == null) {
            throw new IllegalArgumentException("Listing cannot be null");
        }

        if (listing.getListingID() == null || listing.getListingID().isBlank()) {
            throw new IllegalArgumentException("Listing ID cannot be null or blank");
        }

        if (listing.getLandlordID() == null || listing.getLandlordID().isBlank()) {
            throw new IllegalArgumentException("Landlord ID cannot be null or blank");
        }

        if (listingsByID.containsKey(listing.getListingID())) {
            throw new IllegalStateException("ID already in use: " + listing.getListingID());
        }

        listingsByID.put(listing.getListingID(), listing);
    }

    @Override
    public Listing find(String id) {
        return listingsByID.get(id);
    }

    @Override
    public Listing delete(String id) {
        return listingsByID.remove(id);
    }

    @Override
    public boolean isExisting(String id) {
        return listingsByID.containsKey(id);
    }

    @Override
    public int count() {
        return listingsByID.size();
    }

    @Override
    public void deleteAll() {
        listingsByID.clear();
    }

    public Map<String, Listing> getListingsByLandlord(String landlordID) {

        if (landlordID == null || landlordID.isBlank()) {
            throw new IllegalArgumentException("Landlord ID cannot be null or blank");
        }

        Map<String, Listing> result = new HashMap<>();
        for (Listing listing : listingsByID.values()) {
            if (listing.getLandlordID().equals(landlordID)) {
                result.put(listing.getListingID(), listing);
            }
        }
        return Map.copyOf(result);
    }

    public Map<String, Listing> getAllListings() {
        return Map.copyOf(listingsByID);
    }
}
