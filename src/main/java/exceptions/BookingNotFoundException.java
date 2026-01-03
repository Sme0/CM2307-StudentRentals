package exceptions;

public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(String key) {
        super("Booking not found: " + key);
    }
}
