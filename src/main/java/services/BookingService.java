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

    public BookingService(BookingRepository bookingRepository, EventManager eventManager, IDGenerator idGenerator) {
        this.bookingRepository = bookingRepository;
        this.eventManager = eventManager;
        this.idGenerator = idGenerator;
    }

    public Booking createBooking(
            Listing listing,
            User renter,
            LocalDate start,
            LocalDate end
    ) {

        if (!listing.getAvailabilityCalendar().isAvailable(start, end)) {
            throw new IllegalStateException("Dates not available");
        }

        String bookingID = idGenerator.nextBookingID();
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

    public Booking deleteBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);

        bookingRepository.delete(booking.getBookingID());
        eventManager.publish(new BookingDeletedEvent(booking, performingUser));
        return booking;
    }

    public void deleteBookingsForListing(Listing listing) {
        for (Booking booking : bookingRepository.getBookingsByListing(listing.getListingID())) {
            bookingRepository.delete(booking.getBookingID());
            eventManager.publish(new BookingDeletedEvent(booking, null));
        }
    }

    public void deleteBookingsForUser(User user) {
        for (Booking booking : bookingRepository.getBookingsByRenter(user.getUserID())) {
            bookingRepository.delete(booking.getBookingID());
            eventManager.publish(new BookingDeletedEvent(booking, null));
        }
    }

    public List<Booking> getBookingsByRenter(User user) {
        return bookingRepository.getBookingsByRenter(user.getUserID());
    }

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

    public void acceptBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        landlordPermissionCheck(booking, performingUser);

        booking.accept();
        applyMarkedDates(booking);
    }

    public void paymentSucceeded(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);
        booking.paymentSucceeded();
    }

    public void paymentFailed(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);
        booking.paymentFailed();
    }

    public void declineBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        landlordPermissionCheck(booking, performingUser);
        booking.decline();
    }

    public void cancelBooking(Booking booking, User performingUser) {

        if (!bookingRepository.isExisting(booking.getBookingID())) {
            throw new BookingNotFoundException(booking.getBookingID());
        }

        renterPermissionCheck(booking, performingUser);
        booking.cancel();
        applyMarkedDates(booking);
    }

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

    private void renterPermissionCheck(Booking booking, User performingUser) {
        if (!Objects.equals(performingUser, booking.getRenter()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage booking: " + performingUser.getUserID());
        }
    }

    private void landlordPermissionCheck(Booking booking, User performingUser) {
        Listing listing = booking.getListing();
        if (!Objects.equals(performingUser, listing.getLandlord()) && !performingUser.canManageUsers()) {
            throw new PermissionDeniedException("User is not allowed to manage booking: " + performingUser.getUserID());
        }
    }

}
