package ui.menus;

import app.ApplicationContext;
import bookings.Booking;
import bookings.BookingStatus;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;
import users.User;
import users.UserRole;

import java.util.List;

public class BookingsMenu extends UIMenu {

    protected BookingsMenu(ApplicationContext applicationContext, MenuController controller) {
        super("Bookings Menu", applicationContext, controller);
    }

    @Override
    public void buildOptions() {
        options.clear();
        User user = applicationContext.getCurrentUser();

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
        for (int i=1; i<=bookings.size();i++){
            Booking booking = bookings.get(i);
            System.out.println("== " + i + ". " + booking.getBookingID() + " ==\n" +
                    "| Status: " + booking.getStatus() + "\n" +
                    "| Start Date: " + booking.getStartDate() + "\n" +
                    "| End Date: " + booking.getEndDate() + "\n");
        }

        while(true) {
            System.out.println("Enter number to manage booking (or blank to cancel)");
            Integer choice = controller.promptInt(null);

            if (choice == null) {
                return null;
            }

            if (choice < 1 || choice > bookings.size()) {
                System.out.println("Invalid choice");
                continue;
            }

            return bookings.get(choice + 1);
        }
    }

    private void viewMyBookings() {
        User user = applicationContext.getCurrentUser();
        List<Booking> bookings = applicationContext.getBookingService().getBookingsByRenter(user.getUserID());

        if(bookings.isEmpty()){
            System.out.println("You have no bookings");
            return;
        }

        Booking selected = chooseBooking(bookings);

        if (selected == null) {
            return;
        }
        controller.navigateTo(new ManageBookingRenterMenu(applicationContext, controller, selected));
    }

    private void bookingRequests() {
        List<Booking> bookings = applicationContext.getBookingService().getBookingsByLandLord(applicationContext.getCurrentUser().getUserID(), BookingStatus.PENDING);

        if(bookings.isEmpty()){
            System.out.println("You have no bookings");
            return;
        }

        Booking selected = chooseBooking(bookings);

        if (selected == null) {
            return;
        }
        controller.navigateTo(new ManageBookingLandlordMenu(applicationContext, controller, selected));
    }

    private void confirmedBookings() {
        List<Booking> bookings = applicationContext.getBookingService().getBookingsByLandLord(applicationContext.getCurrentUser().getUserID(), BookingStatus.CONFIRMED);

        if(bookings.isEmpty()){
            System.out.println("You have no bookings");
            return;
        }

        Booking selected = chooseBooking(bookings);

        if (selected == null) {
            return;
        }
        controller.navigateTo(new ManageBookingLandlordMenu(applicationContext, controller, selected));
    }

}
