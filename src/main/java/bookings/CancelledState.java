package bookings;

/**
 * Represents the "Cancelled" state of a booking.
 * In this state, no further actions can be made.
 */
public class CancelledState implements BookingState{
    @Override
    public BookingStatus getStatus() {
        return BookingStatus.CANCELLED;
    }

    @Override
    public void accept(Booking booking) {
        throw new IllegalStateException("Cannot accept a cancelled booking");
    }

    @Override
    public void decline(Booking booking) {
        throw new  IllegalStateException("Cannot decline a cancelled booking");
    }

    @Override
    public void paymentSucceeded(Booking booking) {
        throw new IllegalStateException("Cannot process payment for a cancelled booking");
    }

    @Override
    public void paymentFailed(Booking booking) {
        throw new IllegalStateException("Cannot process payment for a cancelled booking");
    }

    @Override
    public void cancel(Booking booking) {
        throw new IllegalStateException("Booking is already cancelled");
    }
}
