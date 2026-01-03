import app.ApplicationContext;
import bookings.Booking;
import listings.Address;
import listings.Listing;
import listings.filtering.BaseSearcher;
import listings.filtering.ListingSearcher;
import listings.filtering.decorators.LocationFilter;
import listings.filtering.decorators.PriceRangeFilter;
import services.BookingService;
import services.ListingService;
import services.UserService;
import users.User;
import users.UserRole;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ApplicationContext applicationContext = ApplicationContext.getInstance();
        UserService userService = applicationContext.getUserService();
        ListingService listingService = applicationContext.getListingService();
        BookingService bookingService = applicationContext.getBookingService();

        User landlord = userService.registerUser(
                UserRole.LANDLORD,
                "John",
                "Smith",
                "johnsmith@email.com",
                "password",
                "+44 01666 822144",
                null
        );

        User rentee =  userService.registerUser(
                UserRole.STUDENT,
                "Sam",
                "Tyler",
                "samtyler@gmail.com",
                "password2",
                "+44 07483 897647",
                null
        );

        User admin = userService.registerUser(
                UserRole.ADMIN,
                "Admin",
                "Admin",
                "admin@email.com",
                "password3",
                "+1",
                null
        );

        Listing listing1 = listingService.createListing(
                landlord.getUserID(),
                "Seaside Property",
                new Address("1", "Burma Road", "Winchester", "Hampshire", "HP13 5HF"),
                200,
                1,
                14,
                30
        );

        listingService.createListing(
                landlord.getUserID(),
                "Studio Property",
                new Address("2", "Burma Road", "Winchester", "Hampshire", "HP13 5HF"),
                100,
                1,
                14,
                30
        );

        listingService.createListing(
                landlord.getUserID(),
                "Town Property",
                new Address("1", "The Street", "Malmesbury", "Wiltshire", "HP13 5HF"),
                150,
                1,
                14,
                30
        );

//        ListingSearcher searcher = new BaseSearcher();
//        searcher = new LocationFilter(searcher, "Winchester");
//        searcher = new PriceRangeFilter(searcher, 100, 300);
//        List<Listing> listings = listingService.searchListings(searcher);
//        for  (Listing listing : listings) {
//            System.out.println(listing.getTitle());
//        }

        User currentUser = applicationContext.login(rentee);

        Booking booking = bookingService.createBooking(
                listing1.getListingID(),
                currentUser.getUserID(),
                LocalDate.of(2025, Month.JANUARY, 10),
                LocalDate.of(2025, Month.JANUARY, 30)
        );

        bookingService.acceptBooking(booking.getBookingID(), landlord);
        System.out.println(booking.getStatus().toString());

        bookingService.paymentFailed(booking.getBookingID(), rentee);
        bookingService.paymentSucceeded(booking.getBookingID(), rentee);

        System.out.println(booking.getStatus().toString());

        bookingService.cancelBooking(booking.getBookingID(), rentee);
        System.out.println(booking.getStatus().toString());


    }



}
