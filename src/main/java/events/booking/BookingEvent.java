package events.booking;

import bookings.Booking;
import events.Event;
import events.EventType;

public abstract class BookingEvent extends Event {

    private final Booking booking;

    protected BookingEvent(Booking booking) {
        this.booking = booking;
    }

    public Booking getBooking() {
        return booking;
    }

}
