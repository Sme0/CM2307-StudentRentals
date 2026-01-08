package app;

import app.listeners.ListingDeletedListener;
import app.listeners.UserDeletedListener;
import bookings.Booking;
import events.EventManager;
import events.EventType;
import listings.Address;
import listings.Listing;
import repositories.BookingRepository;
import repositories.ListingRepository;
import repositories.UserRepository;
import services.BookingService;
import services.ListingService;
import services.UserService;
import users.User;
import users.UserRole;

import java.time.LocalDate;

/**
 * Singleton class that provides access to application services,
 * manages session data, and handles event subscriptions.
 */
public class ApplicationContext {

    // Singleton instance
    private static ApplicationContext instance;

    // Services
    private final UserService userService;
    private final ListingService listingService;
    private final BookingService bookingService;

    private final IDGenerator idGenerator;
    private final EventManager eventManager;

    // Session details
    private User currentUser;

    /**
     * Private constructor that initialises services, event manager,
     * ID generator, and registers event listeners.
     */
    private ApplicationContext() {

        idGenerator = new UuidIDGenerator();
        eventManager = new EventManager();

        userService = new UserService(new UserRepository(), eventManager, idGenerator);
        listingService = new ListingService(new ListingRepository(), eventManager, idGenerator);
        bookingService = new BookingService(new BookingRepository(),  eventManager, idGenerator);

        registerListeners();

        this.currentUser = null;
    }

    /**
     * Returns the singleton instance of ApplicationContext.
     * @return ApplicationContext instance
     */
    public static ApplicationContext getInstance() {
        if (instance == null) {
            instance = new ApplicationContext();
        }
        return instance;
    }

    /**
     * Gets the UserService instance.
     * @return UserService
     */
    public UserService getUserService() {
        return userService;
    }

    /**
     * Gets the ListingService instance.
     * @return ListingService
     */
    public ListingService getListingService() {
        return listingService;
    }

    /**
     * Gets the BookingService instance.
     * @return BookingService
     */
    public BookingService getBookingService() {return bookingService;}

    /**
     * Registers event listeners.
     */
    private void registerListeners() {
        
        eventManager.subscribe(
                new UserDeletedListener(
                        listingService,
                        bookingService
                ),
                EventType.USER_DELETED
        );
        eventManager.subscribe(
                new ListingDeletedListener(bookingService),
                EventType.LISTING_DELETED
        );
    }

    // Session Management

    /**
     * Logs in the provided user if the password matches.
     * @param user User to log in
     * @param password Password to validate
     * @throws IllegalArgumentException if the password does not match
     */
    public void login(User user, String password) {

        if(!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Email and password do not match");
        }

        this.currentUser = user;
    }

    /**
     * Logs out the current user.
     */
    public void logout() {
        this.currentUser = null;
    }

    /**
     * Checks if a user is currently logged in.
     * @return true if logged in, false otherwise
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Gets the logged-in user.
     * @return Current user, null if not logged in
     */
    public User getCurrentUser() {return currentUser;}

    /**
     * Generates sample data for the application.
     */
    public void generateSampleData() {

        User renter = userService.registerUser(
                UserRole.RENTER,
                "Sam",
                "White",
                "renter",
                "password",
                "01346 358426"
        );

        User landlord = userService.registerUser(
                UserRole.LANDLORD,
                "John",
                "Smith",
                "landlord",
                "password",
                "02759 373927"
        );

        Listing studio = listingService.createListing(
                landlord,
                "Large Studio",
                new Address("Adam Street Gardens", "Adam St", "Cardiff", "Wales", "CF10 111"),
                150,
                1,
                2,
                14
        );
        studio.addAmenity("WIFI");
        studio.addAmenity("TV");
        studio.getAvailabilityCalendar().blockDates(
                LocalDate.of(2026, 1, 20),
                LocalDate.of(2026, 1, 22)
        );

        Listing townHouse = listingService.createListing(
                landlord,
                "Semi-detached Town House",
                new Address("31", "Cathays", "Cardiff", "Wales", "CF10 5GB"),
                70,
                2,
                30,
                120
        );
        townHouse.addAmenity("wifi");

        Listing luxuryFlat = listingService.createListing(
                landlord,
                "Luxury Flat",
                new Address("1", "The Gables", "Winchester", "Hampshire", "WS02 8HC"),
                200,
                6,
                60,
                180
        );
        luxuryFlat.addAmenity("parking");

        Booking booking = bookingService.createBooking(
                studio,
                renter,
                LocalDate.of(2026, 1, 10),
                LocalDate.of(2026, 1, 12)
        );
        bookingService.acceptBooking(booking, landlord);
    }

}
