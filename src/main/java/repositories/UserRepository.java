package repositories;

import users.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository implements Repository<User> {

    private final Map<String, User> usersByID = new HashMap<>();
    private final Map<String, User> usersByEmail = new HashMap<>();

    @Override
    public void register(User user) {

        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        if (user.getUserID() == null || user.getUserID().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }

        if (user.getEmailAddress() == null || user.getEmailAddress().isEmpty()) {
            throw new IllegalArgumentException("Email address cannot be null or empty");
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

    @Override
    public User search(String id) {
        return usersByID.get(id);
    }

    public User searchByEmail(String email) {
        return usersByEmail.get(email);
    }

    @Override
    public User delete(String id) {
        User user = usersByID.remove(id);
        if (user != null) {
            usersByEmail.remove(user.getEmailAddress());
        }

        return user;
    }

    @Override
    public boolean isExisting(String id) {
        return usersByID.containsKey(id);
    }

    public boolean isExistingByEmail(String email) {
        return usersByEmail.containsKey(email);
    }

    @Override
    public int count() {
        return usersByID.size();
    }

    @Override
    public void deleteAll() {
        usersByID.clear();
        usersByEmail.clear();
    }

    public void updateEmail(String userID, String newEmail) {
        User user = search(userID);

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
