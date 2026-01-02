package exceptions;

public class ListingNotFoundException extends RuntimeException {
    public ListingNotFoundException(String key) {
        super("Listing not found: " + key);
    }
}
