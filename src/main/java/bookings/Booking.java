package bookings;

import listings.Listing;
import users.User;

import java.time.LocalDate;

/**
 * Represents a booking for a listing by a renter, including booking details,
 * state management and date reservation/release flags
 */
public class Booking {

    private final String bookingID;
    private final Listing listing;
    private final User renter;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final double totalPrice;

    /** Current state of the booking (e.g. pending, accepted etc. */
    private BookingState state;
    /** Flag indicating if dates should be reserved */
    private boolean reserveDates;
    /** Flag indicating if dates should be released */
    private boolean releaseDates;

    /**
     * Constructs a new Booking instance
     * @param bookingID Unique booking ID
     * @param listing Listing being booked
     * @param renter User making the booking
     * @param startDate Start date of the booking
     * @param endDate End date of the booking
     * @param totalPrice Total price of the booking
     */
    public Booking(String bookingID, Listing listing, User renter, LocalDate startDate, LocalDate endDate, double totalPrice) {
        this.bookingID = bookingID;
        this.listing = listing;
        this.renter = renter;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;

        this.state = new PendingState();
    }

    /**
     * Gets the unique booking ID
     * @return booking ID
     */
    public String getBookingID() {
        return bookingID;
    }

    /**
     * Gets the listing associated with the booking
     * @return listing
     */
    public Listing getListing() {
        return listing;
    }

    /**
     * Gets the user who made the booking
     * @return user
     */
    public User getRenter() {
        return renter;
    }

    /**
     * Gets the start date of the booking
     * @return start date
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Gets the end date of the booking
     * @return end date
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Gets the total price of the booking
     * @return total price
     */
    public double getTotalPrice() {
        return totalPrice;
    }

    /**
     * Gets the current status of the booking
     * @return booking status
     */
    public BookingStatus getStatus() {
        return state.getStatus();
    }

    /**
     * Accepts the booking, potentially updating its state.
     */
    public void accept() {
        state.accept(this);
    }

    /**
     * Declines the booking, potentially updating its state.
     */
    public void decline() {
        state.decline(this);
    }

    /**
     * Marks the booking with a successful payment, potentially updating its state.
     */
    public void paymentSucceeded() {
        state.paymentSucceeded(this);
    }

    /**
     * Marks the booking with a failed payment, potentially updating its state.
     */
    public void paymentFailed() {
        state.paymentFailed(this);
    }

    /**
     * Cancels the booking, potentially updating its state.
     */
    public void cancel() {
        state.cancel(this);
    }

    /**
     * Sets the current state of the booking.
     * Package-private for use by {@link BookingState} implementations.
     * @param state new booking state
     */
    void setState(BookingState state) {
        this.state = state;
    }

    /**
     * Marks the booking's date to be reserved.
     * Package-private for use by {@link BookingState} implementations.
     */
    void markDatesToReserve() {
        this.reserveDates = true;
    }

    /**
     * Marks the booking's dates to be released.
     * Package-private for use by {@link BookingState} implementations.
     */
    void markDatesToRelease() {
        this.releaseDates = true;
    }

    /**
     * Checks if the booking's dates should be reserved.
     * @return true if dates should be reserved
     */
    public boolean shouldReserveDates() {
        return reserveDates;
    }

    /**
     * Checks if the booking's dates should be released.
     * @return true if dates should be released
     */
    public boolean shouldReleaseDates() {
        return releaseDates;
    }

    /**
     * Clears the reservation and release flags for the booking's dates.
     */
    public void clearMarkedDates() {
        this.releaseDates = false;
        this.reserveDates = false;
    }
}
