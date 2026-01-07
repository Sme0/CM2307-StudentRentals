package ui.menus;

import bookings.Booking;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;

/**
 * Subclass of {@link UIMenu} specifically for managing bookings as a landlord
 */
public class ManageBookingLandlordMenu extends UIMenu {

    private final Booking booking;

    protected ManageBookingLandlordMenu(MenuController controller, Booking booking) {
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

        switch (booking.getStatus()) {
            case PENDING -> {
                options.add(new UIOption("Accept Booking", this::acceptBooking));
                options.add(new UIOption("Decline Booking", this::declineBooking));
            }
            case AWAITING_PAYMENT, CONFIRMED, DECLINED, CANCELLED -> {
                System.out.println("No actions available.");
                controller.goBack();
            }
        }

        options.add(new UIOption("Back", () -> controller.goBack()));
    }

    private void acceptBooking() {
        try {
            controller.getApplicationContext().getBookingService().acceptBooking(
                    booking,
                    controller.getApplicationContext().getCurrentUser()
            );
            System.out.println("Booking has been accepted. Awaiting renter payment.");
        } catch (Exception e) {
            System.out.println("Error accepting booking: " + e.getMessage());
        }
    }

    private void declineBooking() {
        try {
            controller.getApplicationContext().getBookingService().declineBooking(
                    booking,
                    controller.getApplicationContext().getCurrentUser()
            );
            System.out.println("Booking has been declined.");
        } catch (Exception e) {
            System.out.println("Error declining booking: " + e.getMessage());
        }
    }
}
