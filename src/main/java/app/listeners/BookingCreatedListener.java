package app.listeners;

import bookings.Booking;
import events.EventListener;
import events.booking.BookingRegisteredEvent;

public class BookingCreatedListener implements EventListener<BookingRegisteredEvent> {
    @Override
    public void onEvent(BookingRegisteredEvent event) {
        Booking booking = event.getBooking();

        System.out.println("\nYou have successfully created a booking!\n" +
                "You may continue to payment once your booking has been accepted.\n\n" +
                "Listing: " + booking.getListingID() + "\n" +
                "Start: " + booking.getStartDate() + "\n" +
                "End: " + booking.getEndDate() + "\n");
    }
}

