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
import repositories.ListingRepository;
import users.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BookingService {

    private final EventManager eventManager;
    private final IDGenerator idGenerator;

    private final BookingRepository bookingRepository;
    private final ListingRepository listingRepository;

    public BookingService(BookingRepository bookingRepository, ListingRepository listingRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.bookingRepository = bookingRepository;
        this.listingRepository = listingRepository;
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;
    }

    public Booking createBooking(
            String listingID,
            String renterID,
            LocalDate start,
            LocalDate end
    ) {
        Listing listing = listingRepository.find(listingID);

        if (!listing.getAvailabilityCalendar().isAvailable(start, end)) {
            throw new IllegalStateException("Dates not available");
        }

        String bookingID = idGenerator.nextBookingID();
        if (bookingRepository.isExisting(bookingID)) {
            throw new IllegalStateException("Generated booking ID already exists: " + bookingID);
        }

        Booking booking = new Booking(
                bookingID,
                listingID,
                renterID,
                start,
                end,
                listing.getPricePerDay() * (end.toEpochDay() - start.toEpochDay())
        );
        bookingRepository.register(booking);
        eventManager.publish(new BookingRegisteredEvent(booking));

        return booking;
    }

    public Booking deleteBooking(String bookingID, User performingUser) {

        Booking removed = bookingRepository.find(bookingID);
        if (removed == null) {
            throw new BookingNotFoundException(bookingID);
        }

        renterPermissionCheck(removed, performingUser);

        bookingRepository.delete(bookingID);
        eventManager.publish(new BookingDeletedEvent(removed, performingUser));
        return removed;
    }

    public void deleteBookingsForListing(String listingID) {
        for (Booking booking : bookingRepository.getBookingsByListing(listingID)) {
            bookingRepository.delete(booking.getBookingID());
            eventManager.publish(new BookingDeletedEvent(booking, null));

        }
    }

    public void deleteBookingsForUser(String userID) {
        for (Booking booking : bookingRepository.getBookingsByRenter(userID)) {
            bookingRepository.delete(booking.getBookingID());
            eventManager.publish(new BookingDeletedEvent(booking, null));

        }
    }

    public List<Booking> getBookingsByRenter(String userID) {
        return bookingRepository.getBookingsByRenter(userID);
    }

    public List<Booking> getBookingsByLandLord(String userID, BookingStatus bookingStatus) {
        if (userID == null || userID.isBlank()) {
            throw new IllegalArgumentException("User ID cannot be null or blank");
        }

        List<Booking> bookings = new ArrayList<>();
        for (Booking booking : bookingRepository.getAllBookings()) {
            Listing listing = listingRepository.find(booking.getListingID());
            if (listing.getLandlordID().equals(userID) && (bookingStatus == null || booking.getStatus() == bookingStatus)) {
                bookings.add(booking);
            }
        }
        return List.copyOf(bookings);
    }

    public void acceptBooking(String bookingID, User performingUser) {

        Booking booking = bookingRepository.find(bookingID);
        if (booking == null) {
            throw new BookingNotFoundException(bookingID);
        }

        Listing listing = listingRepository.find(booking.getListingID());
        landlordPermissionCheck(booking, performingUser);

        booking.accept();
        applyMarkedDates(booking);
    }

    public void paymentSucceeded(String bookingID, User performingUser) {

        Booking booking = bookingRepository.find(bookingID);
        if (booking == null) {
            throw new BookingNotFoundException(bookingID);
        }

        renterPermissionCheck(booking, performingUser);
        booking.paymentSucceeded();
    }

    public void paymentFailed(String bookingID, User performingUser) {
        Booking booking = bookingRepository.find(bookingID);
        if (booking == null) {
            throw new BookingNotFoundException(bookingID);
        }

        renterPermissionCheck(booking, performingUser);
        booking.paymentFailed();
    }

    public void declineBooking(String bookingID, User performingUser) {
        Booking booking = bookingRepository.find(bookingID);
        if (booking == null) {
            throw new BookingNotFoundException(bookingID);
        }

        Listing listing = listingRepository.find(booking.getListingID());
        landlordPermissionCheck(booking, performingUser);

        booking.decline();
    }

    public void cancelBooking(String bookingID, User performingUser) {
        Booking booking = bookingRepository.find(bookingID);
        if (booking == null) {
            throw new BookingNotFoundException(bookingID);
        }

        renterPermissionCheck(booking, performingUser);
        booking.cancel();
        applyMarkedDates(booking);
    }

    private void applyMarkedDates(Booking booking) {
        Listing listing = listingRepository.find(booking.getListingID());

        if (booking.shouldReserveDates()) {
            listing.getAvailabilityCalendar().bookDates(booking.getStartDate(), booking.getEndDate());
        }

        if (booking.shouldReleaseDates()) {
            listing.getAvailabilityCalendar().releaseDatesIfType(booking.getStartDate(), AvailabilityType.BOOKED);
        }

        booking.clearMarkedDates();
    }

    private void renterPermissionCheck(Booking booking, User performingUser) {
        if (!Objects.equals(performingUser.getUserID(), booking.getRenterID()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage booking: " + performingUser.getUserID());
        }
    }

    private void landlordPermissionCheck(Booking booking, User performingUser) {
        Listing listing = listingRepository.find(booking.getListingID());
        if (!Objects.equals(performingUser.getUserID(), listing.getLandlordID()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage booking: " + performingUser.getUserID());
        }
    }

}
