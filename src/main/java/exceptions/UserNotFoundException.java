package exceptions;

/**
 * Exception thrown when a user with the specified key is not found.
 */
public class UserNotFoundException extends RuntimeException {

    /**
     * Constructs a new UserNotFoundException.
     *
     * @param key the key of the user that was not found
     */
    public UserNotFoundException(String key) {
        super("User not found: " + key);
    }
}
