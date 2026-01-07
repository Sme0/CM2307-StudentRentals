package events.booking;

import bookings.Booking;
import events.EventType;
import users.User;

/**
 * Event representing the deletion of a booking.
 */
public class BookingDeletedEvent extends BookingEvent {

    private final User performingUser;

    /**
     * Constructs a new BookingDeletedEvent
     *
     * @param booking the booking that was deleted
     * @param performingUser the user who performed the deletion
     */
    public BookingDeletedEvent(Booking booking, User performingUser) {
        super(booking);
        this.performingUser = performingUser;
    }

    /**
     * Returns the user who performed the deletion
     * @return the performing user
     */
    public User getPerformingUser() {return this.performingUser;}

    @Override
    public EventType getType() {
        return EventType.BOOKING_DELETED;
    }
}
