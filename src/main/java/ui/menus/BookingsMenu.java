package ui.menus;

import bookings.Booking;
import bookings.BookingStatus;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;
import users.User;
import users.UserRole;

import java.text.DecimalFormat;
import java.util.List;

/**
 * Subclass of {@link UIMenu} specifically for booking based actions.
 */
public class BookingsMenu extends UIMenu {

    protected BookingsMenu(MenuController controller) {
        super("Bookings Menu", controller);
    }

    @Override
    public void buildOptions() {
        options.clear();
        User user = controller.getApplicationContext().getCurrentUser();

        if (user.getRole() == UserRole.RENTER) {
            options.add(new UIOption("My Bookings", this::viewMyBookings));
        }

        if (user.getRole() == UserRole.LANDLORD) {
            options.add(new UIOption("Booking Requests", this::bookingRequests));
            options.add(new UIOption("Confirmed Bookings", this::confirmedBookings));
        }

        options.add(new UIOption("Back", () -> controller.goBack()));
    }

    private Booking chooseBooking(List<Booking> bookings) {
        for (int i=0; i<bookings.size();i++){
            Booking booking = bookings.get(i);
            DecimalFormat df = new DecimalFormat("#0.00");
            System.out.println("== " + (i+1) + ". " + booking.getBookingID() + " ==\n" +
                    "| Listing ID: " + booking.getListing().getListingID() + "\n" +
                    "| Start: " + booking.getStartDate() + "\n" +
                    "| End: " + booking.getEndDate() + "\n" +
                    "| Total Price: £" + df.format(booking.getTotalPrice()) + "\n" +
                    "| Status: " + booking.getStatus() + "\n"
            );
        }

        Integer choice = controller.getInteger("Enter number to manage booking (leave blank to cancel)", 1, bookings.size(), false);

        if (choice == null) {
            return null;
        }

        return bookings.get(choice - 1);
    }

    private void viewMyBookings() {
        User user = controller.getApplicationContext().getCurrentUser();
        List<Booking> bookings = controller.getApplicationContext().getBookingService().getBookingsByRenter(user);

        if(bookings.isEmpty()){
            System.out.println("You have no bookings");
            return;
        }

        Booking selected = chooseBooking(bookings);

        if (selected == null) {
            return;
        }
        controller.navigateTo(new ManageBookingRenterMenu(controller, selected));
    }

    private void bookingRequests() {
        List<Booking> bookings = controller.getApplicationContext().getBookingService().getBookingsByLandLord(controller.getApplicationContext().getCurrentUser(), BookingStatus.PENDING);

        if(bookings.isEmpty()){
            System.out.println("You have no bookings");
            return;
        }

        Booking selected = chooseBooking(bookings);

        if (selected == null) {
            return;
        }
        controller.navigateTo(new ManageBookingLandlordMenu(controller, selected));
    }

    private void confirmedBookings() {
        List<Booking> bookings = controller.getApplicationContext().getBookingService().getBookingsByLandLord(controller.getApplicationContext().getCurrentUser(), BookingStatus.CONFIRMED);

        if(bookings.isEmpty()){
            System.out.println("You have no bookings");
            return;
        }

        Booking selected = chooseBooking(bookings);

        if (selected == null) {
            return;
        }
        controller.navigateTo(new ManageBookingLandlordMenu(controller, selected));
    }

}
