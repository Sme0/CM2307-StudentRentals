package events.booking;

import bookings.Booking;
import events.Event;

/**
 * Abstract base class for booking-related events.
 * Associates each event with a {@link Booking} instance.
 */
public abstract class BookingEvent extends Event {

    private final Booking booking;

    /**
     * Constructs a new BookingEvent for the specified {@link Booking}.
     *
     * @param booking the {@link Booking} associated with this event
     */
    protected BookingEvent(Booking booking) {
        this.booking = booking;
    }

    /**
     * Gets the {@link Booking} associated with this event.
     *
     * @return the associated {@link Booking}
     */
    public Booking getBooking() {
        return booking;
    }

}
