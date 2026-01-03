package bookings;

public interface BookingState {

    BookingStatus getStatus();

    void accept(Booking booking);
    void decline(Booking booking);
    void paymentSucceeded(Booking booking);
    void paymentFailed(Booking booking);
    void cancel(Booking booking);
}
