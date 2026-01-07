package app;

/**
 * Interface for generating unique IDs for different entities in the application.
 */
public interface IDGenerator {

    /**
     * Generates a unique ID for a {@link users.User}.
     * @return a unique user ID as a string
     */
    String generateUserID();

    /**
     * Generates a unique ID for a {@link listings.Listing}.
     * @return a unique listing ID as a string
     */
    String generateListingID();

    /**
     * Generates a unique ID for a {@link bookings.Booking}.
     * @return a unique booking ID as a String
     */
    String generateBookingID();
}
