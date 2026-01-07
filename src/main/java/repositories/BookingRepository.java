package repositories;

import bookings.Booking;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Repository implementation for managing {@link Booking} entities.
 */
public class BookingRepository implements Repository<Booking> {

    /** Stores bookings mapped by their unique bookingID */
    private final Map<String, Booking> bookingsByID = new HashMap<>();

    /**
     * Registers a new booking with the repository.
     *
     * @param booking the booking to register
     * @throws IllegalArgumentException if booking or required fields are null or blank
     * @throws IllegalStateException if the bookingID is already in use
     */
    @Override
    public void register(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        if (booking.getBookingID() == null || booking.getBookingID().isBlank()) {
            throw new IllegalArgumentException("Booking ID cannot be null or blank");
        }

        if (booking.getListing() == null) {
            throw new IllegalArgumentException("Listing cannot be null");
        }

        if (booking.getRenter() == null) {
            throw new IllegalArgumentException("Renter cannot be null");
        }

        if (bookingsByID.containsKey(booking.getBookingID())) {
            throw new IllegalStateException("ID already in use: " + booking.getBookingID());
        }

        bookingsByID.put(booking.getBookingID(), booking);
    }

    /**
     * Finds a booking by its ID.
     *
     * @param id the unique identifier of the booking
     * @return the booking, or null if not found
     */
    @Override
    public Booking find(String id) {
        return bookingsByID.get(id);
    }

    /**
     * Deletes a booking by its ID.
     *
     * @param id the unique identifier of the booking
     * @return the deleted booking, or null if not found
     */
    @Override
    public Booking delete(String id) {
        return bookingsByID.remove(id);
    }

    /**
     * Checks if a booking with a given ID exists.
     *
     * @param id the unique identifier to check
     * @return true if booking exists, false otherwise
     */
    @Override
    public boolean isExisting(String id) {
        return bookingsByID.containsKey(id);
    }

    /**
     * Returns the total number of bookings in the repository.
     *
     * @return the count of bookings
     */
    @Override
    public int count() {
        return bookingsByID.size();
    }

    /**
     * Deletes all bookings from the repository.
     */
    @Override
    public void deleteAll() {
        bookingsByID.clear();
    }

    /**
     * Retrieves all bookings mae by a specific renter.
     *
     * @param renterID the ID of the renter
     * @return a copy of the list of bookings for the renter
     * @throws IllegalArgumentException if renterID is null or blank
     */
    public List<Booking> getBookingsByRenter(String renterID) {

        if (renterID == null || renterID.isBlank()) {
            throw new IllegalArgumentException("Renter ID cannot be null or blank");
        }

        List<Booking> bookings = new ArrayList<>();
        for (Booking booking : bookingsByID.values()) {
            if (booking.getRenter().getUserID().equals(renterID)) {
                bookings.add(booking);
            }
        }
        return List.copyOf(bookings);
    }

    /**
     * Retrieves all bookings for a specific listing.
     *
     * @param listingID the listing ID
     * @return a list of bookings for the listing
     */
    public List<Booking> getBookingsByListing(String listingID) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookingsByID.values()) {
            if (booking.getListing().getListingID().equals(listingID)) {
                result.add(booking);
            }
        }
        return result;
    }

    /**
     * Retrieves all bookings in the repository.
     *
     * @return a list of all bookings
     */
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookingsByID.values());
    }

}
