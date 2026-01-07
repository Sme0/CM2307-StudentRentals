package exceptions;

/**
 * Exception thrown when a listing with the specified key is not found.
 */
public class ListingNotFoundException extends RuntimeException {

    /**
     * Constructs a new ListingNotFoundException.
     *
     * @param key the key of the listing that was not found
     */
    public ListingNotFoundException(String key) {
        super("Listing not found: " + key);
    }
}
