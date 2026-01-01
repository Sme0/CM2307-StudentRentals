package users;

public class UserFactory {

    public static User createUser(UserRole role, String userID, String firstName, String lastName, String emailAddress, String passwordHash, String phoneNumber, String bio) {
        return switch (role) {
            case STUDENT -> new Student.Builder()
                    .userID(userID)
                    .firstName(firstName)
                    .lastName(lastName)
                    .emailAddress(emailAddress)
                    .passwordHash(passwordHash)
                    .phoneNumber(phoneNumber)
                    .build();
            case LANDLORD -> new Landlord.Builder()
                    .bio(bio)
                    .userID(userID)
                    .firstName(firstName)
                    .lastName(lastName)
                    .emailAddress(emailAddress)
                    .passwordHash(passwordHash)
                    .phoneNumber(phoneNumber)
                    .build();
            case ADMIN -> new Admin.Builder()
                    .userID(userID)
                    .firstName(firstName)
                    .lastName(lastName)
                    .emailAddress(emailAddress)
                    .passwordHash(passwordHash)
                    .phoneNumber(phoneNumber)
                    .build();
            default -> throw new IllegalArgumentException("Invalid role: " + role);
        };
    }
}
