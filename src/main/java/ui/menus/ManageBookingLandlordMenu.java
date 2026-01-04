package ui.menus;

import app.ApplicationContext;
import bookings.Booking;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;

public class ManageBookingLandlordMenu extends UIMenu {

    private final Booking booking;

    protected ManageBookingLandlordMenu(ApplicationContext applicationContext, MenuController controller, Booking booking) {
        super("Manage Booking", applicationContext, controller);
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
            case AWAITING_PAYMENT -> System.out.println("Waiting for renter to complete payment.");
            case CONFIRMED, DECLINED, CANCELLED -> System.out.println("No actions available.");
        }

        options.add(new UIOption("Back", () -> controller.goBack()));
    }

    private void acceptBooking() {
        try {
            applicationContext.getBookingService().acceptBooking(booking.getBookingID(), applicationContext.getCurrentUser());
            System.out.println("Booking has been accepted. Awaiting renter payment.");
        } catch (Exception e) {
            System.out.println("Error accepting booking: " + e.getMessage());
        }
    }

    private void declineBooking() {
        try {
            applicationContext.getBookingService().declineBooking(booking.getBookingID(), applicationContext.getCurrentUser());
            System.out.println("Booking has been declined.");
        } catch (Exception e) {
            System.out.println("Error declining booking: " + e.getMessage());
        }
    }
}
