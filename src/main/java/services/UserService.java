package services;

import app.IDGenerator;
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

/**
 * Service class responsible for managing user-related operations.
 * Primarily interacts with UserRepository for data, but also publishes events to EventManager.
 */
public class UserService {

    private final EventManager eventManager;
    private final IDGenerator idGenerator;
    private final UserRepository userRepository;

    /**
     * Constructs a UserService with its dependencies.
     *
     * @param userRepository The repository storing all User objects
     * @param eventManager The event manager for publishing events
     * @param idGenerator Generates unique UUIDs
     */
    public UserService(UserRepository userRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.userRepository = userRepository;
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;
    }

    /**
     * Registers a new user. Checks for email uniqueness and generates a unique user ID.
     * Publishes a UserRegisteredEvent when successful.
     *
     * @param role Role of the created user
     * @param firstName First name of the user
     * @param lastName Last name of the user
     * @param emailAddress Email address of the user (must be unique)
     * @param password Password for the user
     * @param phoneNumber Phone number of the user
     * @return The new User object
     * @throws EmailAlreadyInUseException if the email address is already in use
     * @throws IllegalStateException if the generated user ID is already in use
     */
    public User registerUser(UserRole role, String firstName, String lastName, String emailAddress, String password, String phoneNumber) {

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
                password,
                phoneNumber
        );

        userRepository.register(user);
        eventManager.publish(new UserRegisteredEvent(user));

        return user;
    }

    /**
     * Retrieves a user by their unique user ID.
     *
     * @param userID the unique identifier of the user
     * @return the User object associated with the given ID
     * @throws UserNotFoundException if no user is found with the given ID
     */
    public User getUserByID(String userID) {
        User user = userRepository.find(userID);
        if (user == null) {
            throw new UserNotFoundException(userID);
        }
        return user;
    }

    /**
     * Retrieves a user by their email address.
     *
     * @param emailAddress the email address of the user
     * @return the User object associated with the given email
     * @throws UserNotFoundException if no user is found with the given email
     */
    public User getUserByEmail(String emailAddress) {
        User user = userRepository.findByEmail(emailAddress);
        if (user == null) {
            throw new UserNotFoundException(emailAddress);
        }
        return user;
    }

    /**
     * Deletes a user by their ID, but only if the performing user has the correct permission.
     * Publishes a UserDeletedEvent upon success.
     *
     * @param user The User object to delete
     * @param performingUser The user performing the deletion
     * @return the deleted User object
     * @throws PermissionDeniedException if the performing user does not have the correct permissions
     * @throws UserNotFoundException if no user is found with the given ID
     */
    public User deleteUser(User user, User performingUser) {

        if(!performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage other users: " + performingUser.getUserID());
        }

        User removed = userRepository.delete(user.getUserID());
        if (removed == null) {
            throw new UserNotFoundException(user.getUserID());
        }


        eventManager.publish(new UserDeletedEvent(removed, performingUser));
        return removed;
    }

    /**
     * Changes the email of a user, but only if the performing usr is the same user or has relevant permissions.
     * Checks for email uniqueness before proceeding.
     *
     * @param user The User object whose email address is to be changed
     * @param newEmail The new email address
     * @param performingUser The user performing the email update
     * @throws PermissionDeniedException if the performing users lacks the correct permission
     * @throws EmailAlreadyInUseException if the new email is already in use
     */
    public void changeUserEmail(User user, String newEmail, User performingUser) {

        if (!Objects.equals(performingUser.getUserID(), user.getUserID()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage other users: " + performingUser.getUserID());
        }

        if (userRepository.isExistingByEmail(newEmail)) {
            throw new EmailAlreadyInUseException(newEmail);
        }

        userRepository.updateEmail(user.getUserID(), newEmail);
    }
}
