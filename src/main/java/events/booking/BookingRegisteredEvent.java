package events.booking;

import bookings.Booking;
import events.EventType;

/**
 * Event representing the registration of a booking.
 */
public class BookingRegisteredEvent extends BookingEvent {

    /**
     * Constructs a new BookingRegisteredEvent
     *
     * @param booking the booking that was registered
     */
    public BookingRegisteredEvent(Booking booking) {super(booking);}

    @Override
    public EventType getType() {
        return EventType.BOOKING_CREATED;
    }
}
