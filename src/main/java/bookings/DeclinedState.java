package bookings;

/**
 * Represents the "Declined" state of booking.
 * In this state, no further actions can be taken.
 */
public class DeclinedState implements BookingState {
    @Override
    public BookingStatus getStatus() {
        return BookingStatus.DECLINED;
    }

    @Override
    public void accept(Booking booking) {
        throw new IllegalStateException("Cannot accept a declined booking");
    }

    @Override
    public void decline(Booking booking) {
        throw new IllegalStateException("Booking is already declined");
    }

    @Override
    public void paymentSucceeded(Booking booking) {
        throw new IllegalStateException("Cannot process payment for a declined booking");
    }

    @Override
    public void paymentFailed(Booking booking) {
        throw new IllegalStateException("Cannot process payment for a declined booking");
    }

    @Override
    public void cancel(Booking booking) {
        throw new IllegalStateException("Cannot cancel a declined booking");
    }
}
