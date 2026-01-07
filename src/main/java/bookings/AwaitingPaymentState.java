package bookings;

/**
 * Represents the "Awaiting Payment" state of booking.
 * In this state, the booking has been accepted and is waiting
 * for payment from the renter.
 */
public class AwaitingPaymentState implements BookingState {

    @Override
    public BookingStatus getStatus() {
        return BookingStatus.AWAITING_PAYMENT;
    }

    @Override
    public void accept(Booking booking) {
        throw new IllegalStateException("Already accepted");
    }

    @Override
    public void decline(Booking booking) {
        throw new IllegalStateException("Cannot decline after acceptance");
    }

    @Override
    public void paymentSucceeded(Booking booking) {
        booking.setState(new ConfirmedState());
    }

    @Override
    public void paymentFailed(Booking booking) {
        // Remains in this state
    }

    @Override
    public void cancel(Booking booking) {
        booking.markDatesToRelease();
        booking.setState(new CancelledState());
    }
}
