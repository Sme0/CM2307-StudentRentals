package exceptions;

/**
 * Exception thrown when an operation is attempted by a user without the required permissions
 */
public class PermissionDeniedException extends RuntimeException {

    /**
     * Constructs a new PermissionDeniedException with the specified detail message.
     *
     * @param message the message explaining the permission issue.
     */
    public PermissionDeniedException(String message) {
        super(message);
    }
}
