package repositories;

import users.User;

import java.util.HashMap;
import java.util.Map;

/**
 * Repository implementation for managing User entities.
 */
public class UserRepository implements Repository<User> {

    /** Stores users mapped by their unique userID. */
    private final Map<String, User> usersByID = new HashMap<>();
    /** Stores users mapped by their unique email address. */
    private final Map<String, User> usersByEmail = new HashMap<>();

    /**
     * Registers a new user in the repository.
     *
     * @param user the user to register
     * @throws IllegalArgumentException if user or required fields are null or blank
     * @throws IllegalStateException if the userID or email are already in use
     */
    @Override
    public void register(User user) {

        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        if (user.getUserID() == null || user.getUserID().isBlank()) {
            throw new IllegalArgumentException("User ID cannot be null or blank");
        }

        if (user.getEmailAddress() == null || user.getEmailAddress().isBlank()) {
            throw new IllegalArgumentException("Email address cannot be null or blank");
        }

        if (usersByID.containsKey(user.getUserID())) {
            throw new IllegalStateException("ID already in use: " + user.getUserID());
        }

        if (usersByEmail.containsKey(user.getEmailAddress())) {
            throw new IllegalStateException("Email already in use: " + user.getEmailAddress());
        }

        usersByID.put(user.getUserID(), user);
        usersByEmail.put(user.getEmailAddress(), user);
    }


    /**
     * Finds a user by their unique ID.
     *
     * @param id the user ID
     * @return the User if found, null otherwise
     */
    @Override
    public User find(String id) {
        return usersByID.get(id);
    }


    /**
     * Finds a user by their email address.
     *
     * @param email the user's email address
     * @return the User if found, null otherwise
     */
    public User findByEmail(String email) {
        return usersByEmail.get(email);
    }


    /**
     * Deletes a user by their unique ID.
     * Also removes the user from the email mapping.
     *
     * @param id the user ID
     * @return the deleted User if found, or null otherwise
     */
    @Override
    public User delete(String id) {
        User user = usersByID.remove(id);
        if (user != null) {
            usersByEmail.remove(user.getEmailAddress());
        }

        return user;
    }

    /**
     * Checks if a user with the given ID exists.
     *
     * @param id the user ID
     * @return true if the user exists, false otherwise
     */
    @Override
    public boolean isExisting(String id) {
        return usersByID.containsKey(id);
    }

    /**
     * Checks if a user with the given email exists.
     *
     * @param email the user's email address
     * @return true if the user exists, false otherwise
     */
    public boolean isExistingByEmail(String email) {
        return usersByEmail.containsKey(email);
    }

    /**
     * Returns the total number of users in the repository.
     *
     * @return the count of users
     */
    @Override
    public int count() {
        return usersByID.size();
    }

    /**
     * Deletes all users from the repository.
     */
    @Override
    public void deleteAll() {
        usersByID.clear();
        usersByEmail.clear();
    }

    /**
     * Updates the email address of a user in the repository. Follows by updating the
     * user's email in its instance.
     * @param userID the user ID
     * @param newEmail the user's new email address
     * @throws IllegalStateException if the user is not found or the email is already in use
     * @throws IllegalArgumentException if the new email is null or blank
     */
    public void updateEmail(String userID, String newEmail) {
        User user = find(userID);

        if (user == null) {
            throw new IllegalStateException("User not found: " + userID);
        }

        if (newEmail == null || newEmail.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        if (newEmail.equals(user.getEmailAddress())) {
            return;
        }

        if (usersByEmail.containsKey(newEmail)) {
            throw new IllegalStateException("Email already in use: " + newEmail);
        }

        usersByEmail.remove(user.getEmailAddress());

        user.setEmailInternal(newEmail);
        usersByEmail.put(newEmail, user);
    }

}
