package services;

import app.IDGenerator;
import bookings.Booking;
import bookings.BookingStatus;
import events.EventManager;
import events.booking.BookingDeletedEvent;
import events.booking.BookingRegisteredEvent;
import exceptions.BookingNotFoundException;
import exceptions.PermissionDeniedException;
import listings.AvailabilityType;
import listings.Listing;
import repositories.BookingRepository;
import users.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Service class responsible for managing booking-related operations.
 * Primarily interacts with BookingRepository for data, but also publishes events to EventManager.
 */
public class BookingService {

    private final EventManager eventManager;
    private final IDGenerator idGenerator;
    private final BookingRepository bookingRepository;

    /**
     * Constructs a BookingService instance with its dependencies.
     *
     * @param bookingRepository the repository for bookings
     * @param eventManager the event manager for publishing events
     * @param idGenerator generates unique UUIDs
     */
    public BookingService(BookingRepository bookingRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.bookingRepository = bookingRepository;
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;
    }

    /**
     * Creates and registers a new booking for the specified listing and renter.
     * Publishes a BookingRegisteredEvent upon successful creation.
     *
     * @param listing the listing to be booked
     * @param renter the user making the booking
     * @param start the start date of the booking
     * @param end the end date of the booking
     * @return the created Booking
     * @throws PermissionDeniedException if the renter is not allowed to book listings
     * @throws IllegalStateException if the dates are not available or booking ID already exists
     * @throws IllegalArgumentException if the stay duration is invalid
     */
    public Booking createBooking(
            Listing listing,
            User renter,
            LocalDate start,
            LocalDate end
    ) {

        if(!renter.canBookListing()) {
            throw new PermissionDeniedException("User not allowed to book listings");
        }

        if (!listing.getAvailabilityCalendar().isAvailable(start, end)) {
            throw new IllegalStateException("Dates not available");
        }

        long stayDays = end.toEpochDay() - start.toEpochDay();
        if (stayDays < listing.getMinStayDays() || stayDays > listing.getMaxStayDays()) {
            throw new IllegalArgumentException("Invalid stay duration. Must be between " +  listing.getMinStayDays() + " and " + listing.getMaxStayDays() + " days.");
        }

        String bookingID = idGenerator.generateBookingID();
        if (bookingRepository.isExisting(bookingID)) {
            throw new IllegalStateException("Generated booking ID already exists: " + bookingID);
        }

        Booking booking = new Booking(
                bookingID,
                listing,
                renter,
                start,
                end,
                listing.getPricePerDay() * (end.toEpochDay() - start.toEpochDay())
        );
        bookingRepository.register(booking);
        eventManager.publish(new BookingRegisteredEvent(booking));

        return booking;
    }

    /**
     * Deletes a booking if the performing user is authorized.
     * Publishes a BookingDeletedEvent upon successful deletion.
     *
     * @param booking the booking to delete
     * @param performingUser the user performing the deletion
     * @return the deleted Booking
     * @throws BookingNotFoundException if the booking does not exist
     * @throws PermissionDeniedException if the user is not authorized to delete the booking
     */
    public Booking deleteBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);

        bookingRepository.delete(booking.getBookingID());
        eventManager.publish(new BookingDeletedEvent(booking, performingUser));
        return booking;
    }

    /**
     * Deletes all bookings for the specified listing.
     * Publishes a BookingDeletedEvent for each deleted booking.
     *
     * @param listing the listing whose bookings are to be deleted
     */
    public void deleteBookingsForListing(Listing listing) {
        for (Booking booking : bookingRepository.getBookingsByListing(listing.getListingID())) {
            bookingRepository.delete(booking.getBookingID());
            eventManager.publish(new BookingDeletedEvent(booking, null));
        }
    }

    /**
     * Deletes all bookings for the specified user.
     * Publishes a BookingDeletedEvent for each deleted booking.
     *
     * @param user the user whose bookings are to be deleted
     */
    public void deleteBookingsForUser(User user) {
        for (Booking booking : bookingRepository.getBookingsByRenter(user.getUserID())) {
            bookingRepository.delete(booking.getBookingID());
            eventManager.publish(new BookingDeletedEvent(booking, null));
        }
    }

    /**
     * Retrieves all bookings made by the specified renter.
     *
     * @param user the renter user
     * @return a list of bookings made by the renter
     */
    public List<Booking> getBookingsByRenter(User user) {
        return bookingRepository.getBookingsByRenter(user.getUserID());
    }

    /**
     * Retrieves all bookings for listings owned by the specified landlord,
     * optionally filtered by booking status.
     *
     * @param user the landlord user
     * @param bookingStatus the booking status to filter by (nullable)
     * @return a list of bookings for the landlord's listings
     */
    public List<Booking> getBookingsByLandLord(User user, BookingStatus bookingStatus) {

        List<Booking> bookings = new ArrayList<>();
        for (Booking booking : bookingRepository.getAllBookings()) {
            Listing listing = booking.getListing();
            if (listing.getLandlord().equals(user) && (bookingStatus == null || booking.getStatus() == bookingStatus)) {
                bookings.add(booking);
            }
        }
        return List.copyOf(bookings);
    }

    /**
     * Accepts a booking if the performing user is authorized.
     * Applies marked dates to the listing's availability calendar.
     *
     * @param booking the booking to accept
     * @param performingUser the user performing the action
     * @throws BookingNotFoundException if the booking does not exist
     * @throws PermissionDeniedException if the user is not authorized to accept the booking
     */
    public void acceptBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        landlordPermissionCheck(booking, performingUser);

        booking.accept();
        applyMarkedDates(booking);
    }

    /**
     * Marks a booking as payment succeeded if the performing user is authorized.
     *
     * @param booking the booking to update
     * @param performingUser the user performing the action
     * @throws BookingNotFoundException if the booking does not exist
     * @throws PermissionDeniedException if the user is not authorized to update the booking
     */
    public void paymentSucceeded(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);
        booking.paymentSucceeded();
    }

    /**
     * Marks a booking as payment failed if the performing user is authorized.
     *
     * @param booking the booking to update
     * @param performingUser the user performing the action
     * @throws BookingNotFoundException if the booking does not exist
     * @throws PermissionDeniedException if the user is not authorized to update the booking
     */
    public void paymentFailed(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);
        booking.paymentFailed();
    }

    /**
     * Declines a booking if the performing user is authorized.
     *
     * @param booking the booking to decline
     * @param performingUser the user performing the action
     * @throws BookingNotFoundException if the booking does not exist
     * @throws PermissionDeniedException if the user is not authorized to decline the booking
     */
    public void declineBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        landlordPermissionCheck(booking, performingUser);
        booking.decline();
    }

    /**
     * Cancels a booking if the performing user is authorized.
     * Applies marked dates to the listing's availability calendar.
     *
     * @param booking the booking to cancel
     * @param performingUser the user performing the action
     * @throws BookingNotFoundException if the booking does not exist
     * @throws PermissionDeniedException if the user is not authorized to cancel the booking
     */
    public void cancelBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);
        booking.cancel();
        applyMarkedDates(booking);
    }

    /**
     * Applies marked dates to the listing's availability calendar based on the booking's date flags.
     * Books or releases dates as needed and clears marked dates from the booking.
     *
     * @param booking the booking whose dates to apply
     */
    private void applyMarkedDates(Booking booking) {
        Listing listing = booking.getListing();

        if (booking.shouldReserveDates()) {
            listing.getAvailabilityCalendar().bookDates(booking.getStartDate(), booking.getEndDate());
        }

        if (booking.shouldReleaseDates()) {
            listing.getAvailabilityCalendar().releaseDatesIfType(booking.getStartDate(), AvailabilityType.BOOKED);
        }

        booking.clearMarkedDates();
    }

    /**
     * Checks if the performing user has permission to manage the booking as a renter.
     *
     * @param booking the booking to check
     * @param performingUser the user performing the action
     * @throws PermissionDeniedException if the user is not authorized
     */
    private void renterPermissionCheck(Booking booking, User performingUser) {
        if (!Objects.equals(performingUser, booking.getRenter()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage booking: " + performingUser.getUserID());
        }
    }

    /**
     * Checks if the performing user has permission to manage the booking as a landlord.
     *
     * @param booking the booking to check
     * @param performingUser the user performing the action
     * @throws PermissionDeniedException if the user is not authorized
     */
    private void landlordPermissionCheck(Booking booking, User performingUser) {
        Listing listing = booking.getListing();
        if (!Objects.equals(performingUser, listing.getLandlord()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage booking: " + performingUser.getUserID());
        }
    }

}
