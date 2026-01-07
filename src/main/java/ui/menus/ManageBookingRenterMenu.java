package ui.menus;

import bookings.Booking;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;

/**
 * Subclass of {@link UIMenu} specifically for managing bookings as a renter
 */
public class ManageBookingRenterMenu extends UIMenu {

    private final Booking booking;

    protected ManageBookingRenterMenu(MenuController controller, Booking booking) {
        super("Manage Booking", controller);
        this.booking = booking;
    }

    @Override
    public void buildOptions() {
        options.clear();

        System.out.println("\nBooking ID: " + booking.getBookingID());
        System.out.println("Status: " + booking.getStatus() + "\n" +
                "| Start Date: " + booking.getStartDate() +"\n" +
                "| End Date: " + booking.getEndDate() + "\n");


        UIOption cancelBooking = new UIOption("Cancel Booking", this::cancelBooking);

        switch(booking.getStatus()) {
            case PENDING, CONFIRMED -> options.add(cancelBooking);
            case AWAITING_PAYMENT ->  {
                options.add(new UIOption("Pay Now", this::payForBooking));
                options.add(cancelBooking);
            }
            case CANCELLED, DECLINED -> {
                System.out.println("No actions available.");
                controller.goBack();
            }
        }
        options.add(new UIOption("Back", () -> controller.goBack()));
    }

    private void payForBooking() {
        try {
            controller.getApplicationContext().getBookingService().paymentSucceeded(
                    booking,
                    controller.getApplicationContext().getCurrentUser()
            );
            System.out.println("Payment Successful. Booking confirmed.");
        } catch (Exception e) {
            System.out.println("Payment Failed: " + e.getMessage());
        }
    }

    private void cancelBooking() {
        try {
            controller.getApplicationContext().getBookingService().cancelBooking(
                    booking,
                    controller.getApplicationContext().getCurrentUser()
            );
            System.out.println("Booking Cancelled.");
            controller.goBack();
        } catch (Exception e) {
            System.out.println("Error cancelling booking: " + e.getMessage());
        }
    }
}
