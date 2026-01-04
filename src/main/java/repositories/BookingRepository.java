package repositories;

import bookings.Booking;
import users.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BookingRepository implements Repository<Booking> {

    private final Map<String, Booking> bookingsByID = new HashMap<>();

    @Override
    public void register(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        if (booking.getBookingID() == null || booking.getBookingID().isBlank()) {
            throw new IllegalArgumentException("Booking ID cannot be null or blank");
        }

        if (booking.getListingID() == null || booking.getListingID().isBlank()) {
            throw new IllegalArgumentException("Listing ID cannot be null or blank");
        }

        if (booking.getRenterID() == null || booking.getRenterID().isBlank()) {
            throw new IllegalArgumentException("Renter ID cannot be null or blank");
        }

        if (bookingsByID.containsKey(booking.getBookingID())) {
            throw new IllegalStateException("ID already in use: " + booking.getBookingID());
        }

        bookingsByID.put(booking.getBookingID(), booking);
    }

    @Override
    public Booking find(String id) {
        return bookingsByID.get(id);
    }

    @Override
    public Booking delete(String id) {
        return bookingsByID.remove(id);
    }

    @Override
    public boolean isExisting(String id) {
        return bookingsByID.containsKey(id);
    }

    @Override
    public int count() {
        return bookingsByID.size();
    }

    @Override
    public void deleteAll() {
        bookingsByID.clear();
    }

    public List<Booking> getBookingsByRenter(String renterID) {

        if (renterID == null || renterID.isBlank()) {
            throw new IllegalArgumentException("Renter ID cannot be null or blank");
        }

        List<Booking> bookings = new ArrayList<>();
        for (Booking booking : bookingsByID.values()) {
            if (booking.getRenterID().equals(renterID)) {
                bookings.add(booking);
            }
        }
        return List.copyOf(bookings);
    }

    public List<Booking> getBookingsByListing(String listingID) {
        List<Booking> result = new ArrayList<>();
        for (Booking booking : bookingsByID.values()) {
            if (booking.getListingID().equals(listingID)) {
                result.add(booking);
            }
        }
        return result;
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookingsByID.values());
    }

}
