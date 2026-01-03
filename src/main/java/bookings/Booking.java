package bookings;

import java.time.LocalDate;

public class Booking {

    private final String bookingID;
    private final String listingID;
    private final String renterID;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final float totalPrice;

    private BookingState state;
    private boolean reserveDates;
    private boolean releaseDates;

    public Booking(String bookingID, String listingID, String renterID, LocalDate startDate, LocalDate endDate, float totalPrice) {
        this.bookingID = bookingID;
        this.listingID = listingID;
        this.renterID = renterID;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalPrice = totalPrice;

        this.state = new PendingState();
    }

    public String getBookingID() {
        return bookingID;
    }

    public String getListingID() {
        return listingID;
    }

    public String getRenterID() {
        return renterID;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public float getTotalPrice() {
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
