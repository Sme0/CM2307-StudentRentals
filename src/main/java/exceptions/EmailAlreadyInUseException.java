package exceptions;

public class EmailAlreadyInUseException extends RuntimeException {
    public EmailAlreadyInUseException(String emailAddress) {
        super("Email already in use: " + emailAddress);
    }
}
