package users;

public class UserFactory {

    public static User createUser(UserRole role, String userID, String firstName, String lastName, String emailAddress, String password, String phoneNumber) {
        return switch (role) {
            case RENTER -> new Student.Builder()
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
