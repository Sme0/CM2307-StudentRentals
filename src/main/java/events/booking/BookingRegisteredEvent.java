package events.booking;

import bookings.Booking;
import events.EventType;

public class BookingRegisteredEvent extends BookingEvent {

    public BookingRegisteredEvent(Booking booking) {super(booking);}

    @Override
    public EventType getType() {
        return EventType.BOOKING_CREATED;
    }
}
