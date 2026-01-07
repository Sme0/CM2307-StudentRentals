package exceptions;

/**
 * Exception thrown when an attempt is made to use an email address already in use.
 */
public class EmailAlreadyInUseException extends RuntimeException {

    /**
     * Constructs a new EmailAlreadyInUseException.
     *
     * @param emailAddress the email address that is already in use
     */
    public EmailAlreadyInUseException(String emailAddress) {
        super("Email already in use: " + emailAddress);
    }
}
