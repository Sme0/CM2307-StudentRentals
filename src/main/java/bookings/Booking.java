package bookings;

import listings.Listing;
import users.User;

import java.time.LocalDate;

public class Booking {

    private final String bookingID;
    private final Listing listing;
    private final User renter;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final double totalPrice;

    private BookingState state;
    private boolean reserveDates;
    private boolean releaseDates;

    public Booking(String bookingID, Listing listing, User renter, LocalDate startDate, LocalDate endDate, double totalPrice) {
        this.bookingID = bookingID;
        this.listing = listing;
        this.renter = renter;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;

        this.state = new PendingState();
    }

    public String getBookingID() {
        return bookingID;
    }

    public Listing getListing() {
        return listing;
    }

    public User getRenter() {
        return renter;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public BookingStatus getStatus() {
        return state.getStatus();
    }

    public void accept() {
        state.accept(this);
    }

    public void decline() {
        state.decline(this);
    }

    public void paymentSucceeded() {
        state.paymentSucceeded(this);
    }

    public void paymentFailed() {
        state.paymentFailed(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    void setState(BookingState state) {
        this.state = state;
    }

    void markDatesToReserve() {
        this.reserveDates = true;
    }

    void markDatesToRelease() {
        this.releaseDates = true;
    }

    public boolean shouldReserveDates() {
        return reserveDates;
    }
    public boolean shouldReleaseDates() {
        return releaseDates;
    }

    public void clearMarkedDates() {
        this.releaseDates = false;
        this.reserveDates = false;
    }
}
