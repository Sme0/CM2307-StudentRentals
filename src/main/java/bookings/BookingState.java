package bookings;

/**
 * Interface representing the state of a booking.
 * Defines actions that can be performed on a booking given its state.
 */
public interface BookingState {

    /**
     * Gets the current status of the {@link Booking}.
     * @return the booking status
     */
    BookingStatus getStatus();

    /**
     * Accepts the booking.
     * @param booking the booking to accept
     */
    void accept(Booking booking);

    /**
     * Declines the booking.
     * @param booking the booking to decline
     */
    void decline(Booking booking);

    /**
     * Marks the booking with a successful payment.
     * @param booking the booking to update
     */
    void paymentSucceeded(Booking booking);

    /**
     * Marks the booking with a failed payment.
     * @param booking the booking to update
     */
    void paymentFailed(Booking booking);

    /**
     * Cancels the booking.
     * @param booking the booking to cancel
     */
    void cancel(Booking booking);
}
