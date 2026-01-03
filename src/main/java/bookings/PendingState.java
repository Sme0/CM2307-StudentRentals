package bookings;

public class PendingState implements BookingState {
    @Override
    public BookingStatus getStatus() {
        return BookingStatus.PENDING;
    }

    @Override
    public void accept(Booking booking) {
        booking.markDatesToReserve();
        booking.setState(new AwaitingPaymentState());
    }

    @Override
    public void decline(Booking booking) {
        booking.setState(new DeclinedState());
    }

    @Override
    public void paymentSucceeded(Booking booking) {
        throw new IllegalStateException("Payment not allowed in Pending State");
    }

    @Override
    public void paymentFailed(Booking booking) {
        throw new IllegalStateException("Payment not allowed in Pending State");
    }

    @Override
    public void cancel(Booking booking) {
        booking.setState(new CancelledState());
    }
}
