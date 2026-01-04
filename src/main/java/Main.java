import app.ApplicationContext;
import bookings.Booking;
import listings.Address;
import listings.Listing;
import ui.MenuController;
import ui.UIMenu;
import ui.menus.MainMenu;
import users.User;
import users.UserRole;

import java.time.LocalDate;
import java.time.Month;


public class Main {

    public static void main(String[] args) {
        ApplicationContext applicationContext = ApplicationContext.getInstance();
        MenuController menuController = new MenuController();
        UIMenu mainMenu = new MainMenu(applicationContext, menuController);

        User renter = applicationContext.getUserService().registerUser(
                UserRole.RENTER,
                "Sam",
                "Tyler",
                "sam",
                "sam",
                "123"
        );

        User landlord = applicationContext.getUserService().registerUser(
                UserRole.LANDLORD,
                "John",
                "Smith",
                "john",
                "john",
                "456"
        );

        User admin = applicationContext.getUserService().registerUser(
                UserRole.ADMIN,
                "Adam",
                "Jones",
                "adam",
                "adam",
                "789"
        );

        Listing studio = applicationContext.getListingService().createListing(
                landlord.getUserID(),
                "Large Studio",
                new Address("Adam Street Gardens", "Adam St", "Cardiff", "Wales", "CF10 111"),
                150,
                1,
                5,
                30
        );

        Booking booking1 = applicationContext.getBookingService().createBooking(studio.getListingID(), admin.getUserID(), LocalDate.of(2026, Month.JANUARY, 1), LocalDate.of(2026, Month.JANUARY, 10));
        menuController.start(mainMenu);
    }
}
