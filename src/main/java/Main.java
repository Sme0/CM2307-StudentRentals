import app.ApplicationContext;
import listings.Address;
import listings.Listing;
import listings.filtering.BaseSearcher;
import listings.filtering.ListingSearcher;
import listings.filtering.decorators.LocationFilter;
import listings.filtering.decorators.PriceRangeFilter;
import services.ListingService;
import services.UserService;
import users.User;
import users.UserRole;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        ApplicationContext applicationContext = ApplicationContext.getInstance();
        UserService userService = applicationContext.getUserService();
        ListingService listingService = applicationContext.getListingService();

        User landlord = userService.registerUser(
                UserRole.LANDLORD,
                "Sam",
                "Tyler",
                "samtyler@email.com",
                "password",
                "+44 01666 822144",
                null);


        listingService.createListing(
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

        ListingSearcher searcher = new BaseSearcher();
        searcher = new LocationFilter(searcher, "Winchester");
        searcher = new PriceRangeFilter(searcher, 50, 90);
        List<Listing> listings = listingService.searchListings(searcher);
        for  (Listing listing : listings) {
            System.out.println(listing.getTitle());
        }
    }

}
