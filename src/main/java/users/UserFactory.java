package users;

/**
 * Factory class for creating {@link User} instances based on their role.
 * Provides a static method to construct a {@link Renter}, {@link Landlord} or {@link Admin}.
 */
public class UserFactory {

    /**
     * Creates a {@link User} instance of the specified role.
     *
     * @param role the role of the user to create
     * @param userID the unique identifier for the user
     * @param firstName the user's first name
     * @param lastName the user's last name
     * @param emailAddress the user's email address
     * @param password the user's password
     * @param phoneNumber the user's phone number
     * @return a new {@link User} instance corresponding to the specified role
     * @throws IllegalArgumentException if the role is invalid
     */
    public static User createUser(UserRole role, String userID, String firstName, String lastName, String emailAddress, String password, String phoneNumber) {
        return switch (role) {
            case RENTER -> new Renter.Builder()
                    .userID(userID)
                    .firstName(firstName)
                    .lastName(lastName)
                    .emailAddress(emailAddress)
                    .password(password)
                    .phoneNumber(phoneNumber)
                    .build();
            case LANDLORD -> new Landlord.Builder()
                    .userID(userID)
                    .firstName(firstName)
                    .lastName(lastName)
                    .emailAddress(emailAddress)
                    .password(password)
                    .phoneNumber(phoneNumber)
                    .build();
            case ADMIN -> new Admin.Builder()
                    .userID(userID)
                    .firstName(firstName)
                    .lastName(lastName)
                    .emailAddress(emailAddress)
                    .password(password)
                    .phoneNumber(phoneNumber)
                    .build();
            default -> throw new IllegalArgumentException("Invalid role: " + role);
        };
    }
}
