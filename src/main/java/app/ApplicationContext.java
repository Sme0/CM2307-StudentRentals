package app;

import app.listeners.UserCreatedListener;
import app.listeners.UserDeletedListener;
import events.EventManager;
import events.EventType;
import events.user.UserRegisteredEvent;
import repositories.ListingRepository;
import repositories.UserRepository;
import services.ListingService;
import services.UserService;
import users.User;

public class ApplicationContext {

    private static ApplicationContext instance;

    // Repositories
    UserRepository userRepository;
    ListingRepository listingRepository;
    // TODO: Add repos

    // Services
    UserService userService;
    ListingService listingService;
    // TODO: Add services

    IDGenerator idGenerator;
    EventManager eventManager;

    // Session details
    private User currentUser;

    private ApplicationContext() {

        idGenerator = new UuidIDGenerator();
        eventManager = new EventManager();

        userRepository = new UserRepository();
        listingRepository = new ListingRepository();
        //TODO: Initialise repos

        userService = new UserService(userRepository, eventManager, idGenerator);
        listingService = new ListingService(listingRepository, eventManager, idGenerator);
        //TODO: Initialise services etc

        registerListeners();

        this.currentUser = null;
    }

    public static ApplicationContext getInstance() {
        if (instance == null) {
            instance = new ApplicationContext();
        }
        return instance;
    }

    public UserService getUserService() {
        return userService;
    }

    public ListingService getListingService() {
        return listingService;
    }

    private void registerListeners() {

        eventManager.subscribe(
                new UserCreatedListener(),
                EventType.USER_CREATED
        );

        eventManager.subscribe(
                new UserDeletedListener(),
                EventType.USER_DELETED
        );
    }

    // Session Management
    //TODO: Does this need to be in a separate class?

    public void login(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        this.currentUser = user;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    //TODO
    public void generateSampleData() {}

}
