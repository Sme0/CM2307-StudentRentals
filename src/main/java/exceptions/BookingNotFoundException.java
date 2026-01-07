package exceptions;

/**
 * Exception thrown when a booking with the specified key is not found
 */
public class BookingNotFoundException extends RuntimeException {

    /**
     * Constructs a new BookingNotFoundException.
     *
     * @param key the key of the booking that was not found
     */
    public BookingNotFoundException(String key) {
        super("Booking not found: " + key);
    }
}
