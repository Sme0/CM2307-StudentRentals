package bookings;

/**
 * Represents the "Confirmed" stage of booking.
 * In this state, the booking has been successfully paid, and
 * now can only be cancelled by the renter.
 */
public class ConfirmedState implements BookingState {

    @Override
    public BookingStatus getStatus() {
        return BookingStatus.CONFIRMED;
    }

    @Override
    public void accept(Booking booking) {
        throw new IllegalStateException("Already confirmed");
    }

    @Override
    public void decline(Booking booking) {
        throw new IllegalStateException("Already confirmed");
    }

    @Override
    public void paymentSucceeded(Booking booking) {
        throw new IllegalStateException("Already confirmed");
    }

    @Override
    public void paymentFailed(Booking booking) {
        throw new IllegalStateException("Payment has already succeeded");
    }

    @Override
    public void cancel(Booking booking) {
        booking.markDatesToRelease();
        booking.setState(new CancelledState());
    }
}
