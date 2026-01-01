package services;

import app.IDGenerator;
import app.listeners.UserCreatedListener;
import events.EventManager;
import events.user.UserDeletedEvent;
import events.user.UserRegisteredEvent;
import exceptions.EmailAlreadyInUseException;
import exceptions.PermissionDeniedException;
import exceptions.UserNotFoundException;
import repositories.UserRepository;
import users.User;
import users.UserFactory;
import users.UserRole;

import java.util.Objects;

public class UserService {

    private final EventManager eventManager;
    private final IDGenerator idGenerator;

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;

        this.userRepository = userRepository;
    }

    public User registerUser(UserRole role, String firstName, String lastName, String emailAddress, String passwordHash, String phoneNumber, String bio) {

        if (userRepository.isExistingByEmail(emailAddress)) {
            throw new EmailAlreadyInUseException(emailAddress);
        }

        String userID = idGenerator.generateUserID();
        if (userRepository.isExisting(userID)) {
            throw new IllegalStateException("Generated user ID already exists: " + userID);
        }

        User user = UserFactory.createUser(
                role,
                userID,
                firstName,
                lastName,
                emailAddress,
                passwordHash,
                phoneNumber,
                bio
        );

        userRepository.register(user);
        eventManager.publish(new UserRegisteredEvent(user));

        return user;
    }

    public User getUserByID(String userID) {
        User user = userRepository.search(userID);
        if (user == null) {
            throw new UserNotFoundException(userID);
        }
        return user;
    }

    public User getUserByEmail(String emailAddress) {
        User user = userRepository.searchByEmail(emailAddress);
        if (user == null) {
            throw new UserNotFoundException(emailAddress);
        }
        return user;
    }

    public User deleteUser(String userID, String performingUserID) {
        User performingUser = getUserByID(performingUserID);

        if(!performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage other users: " + performingUser.getUserID());
        }

        User removed = userRepository.delete(userID);
        if (removed == null) {
            throw new UserNotFoundException(userID);
        }


        eventManager.publish(new UserDeletedEvent(removed, performingUser));
        return removed;
    }

    public void changeUserEmail(String userID, String newEmail, User performingUser) {

        if (!Objects.equals(performingUser.getUserID(), userID) || !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage other users: " + performingUser.getUserID());
        }

        if (userRepository.isExistingByEmail(newEmail)) {
            throw new EmailAlreadyInUseException(newEmail);
        }

        userRepository.updateEmail(userID, newEmail);
    }
}
