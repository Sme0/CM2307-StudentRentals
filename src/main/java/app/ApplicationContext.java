package app;

import app.listeners.BookingCreatedListener;
import app.listeners.ListingDeletedListener;
import app.listeners.UserCreatedListener;
import app.listeners.UserDeletedListener;
import events.EventManager;
import events.EventType;
import events.user.UserRegisteredEvent;
import repositories.BookingRepository;
import repositories.ListingRepository;
import repositories.UserRepository;
import services.BookingService;
import services.ListingService;
import services.UserService;
import users.User;

import java.awt.print.Book;

public class ApplicationContext {

    private static ApplicationContext instance;

    // Repositories
    private final UserRepository userRepository;
    private final ListingRepository listingRepository;
    private final BookingRepository bookingRepository;

    // Services
    private final UserService userService;
    private final ListingService listingService;
    private final BookingService bookingService;

    private final IDGenerator idGenerator;
    private final EventManager eventManager;

    // Session details
    private User currentUser;

    private ApplicationContext() {

        idGenerator = new UuidIDGenerator();
        eventManager = new EventManager();

        userRepository = new UserRepository();
        listingRepository = new ListingRepository();
        bookingRepository = new BookingRepository();

        userService = new UserService(userRepository, eventManager, idGenerator);
        listingService = new ListingService(listingRepository, bookingRepository, eventManager, idGenerator);
        bookingService = new BookingService(bookingRepository, listingRepository,  eventManager, idGenerator);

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

    public BookingService getBookingService() {return bookingService;}

    private void registerListeners() {

        eventManager.subscribe(
                new UserCreatedListener(),
                EventType.USER_CREATED
        );

        eventManager.subscribe(
                new UserDeletedListener(
                        listingService,
                        bookingService
                ),
                EventType.USER_DELETED
        );

        eventManager.subscribe(
                new BookingCreatedListener(),
                EventType.BOOKING_CREATED
        );

        eventManager.subscribe(
                new ListingDeletedListener(bookingService),
                EventType.LISTING_DELETED
        );
    }

    // Session Management

    public void login(User user, String password) {

        if(!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Email and password do not match");
        }

        this.currentUser = user;
    }

    public void logout() {
        this.currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public User getCurrentUser() {return currentUser;}

    //TODO
    public void generateSampleData() {}

}
