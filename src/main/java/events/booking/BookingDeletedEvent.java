package events.booking;

import bookings.Booking;
import events.EventType;
import users.User;

public class BookingDeletedEvent extends BookingEvent {

    private final User performingUser;

    public BookingDeletedEvent(Booking booking, User performingUser) {
        super(booking);
        this.performingUser = performingUser;
    }

    public User getPerformingUser() {return this.performingUser;}

    @Override
    public EventType getType() {
        return null;
    }
}
