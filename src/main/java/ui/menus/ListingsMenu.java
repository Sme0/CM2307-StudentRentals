package ui.menus;

import bookings.Booking;
import listings.Address;
import listings.Listing;
import listings.filtering.BaseSearcher;
import listings.filtering.ListingSearcher;
import listings.filtering.decorators.AmenitiesFilter;
import listings.filtering.decorators.LocationFilter;
import listings.filtering.decorators.PriceRangeFilter;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;
import users.Landlord;
import users.User;
import users.UserRole;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Subclass of {@link UIMenu} specifically for listing based actions.
 */
public class ListingsMenu extends UIMenu {

    protected ListingsMenu(MenuController controller) {
        super("Listings Menu", controller);
    }

    @Override
    public void buildOptions() {
        options.clear();
        User user = controller.getApplicationContext().getCurrentUser();

        if (user.getRole() == UserRole.RENTER) {
            options.add(new UIOption("Search Listings", this::searchListings));
        } else if (user.getRole() == UserRole.LANDLORD) {
            options.add(new UIOption("Create Listing", this::createListing));
            options.add(new UIOption("View my Listings", this::viewMyListings));
        }
        options.add(new UIOption("Back", () ->
                controller.goBack()));
    }

    private void createListing() {
        String title = controller.getString("Title");
        String building = controller.getString("Building");
        String street = controller.getString("Street");
        String city = controller.getString("City");
        String county = controller.getString("County");
        String postCode = controller.getString("Postcode");
        double pricePerDay = controller.getDouble("Price per day", 1.0, Double.MAX_VALUE, true);
        int maxGuests = controller.getInteger("Maximum Guests", 1, Integer.MAX_VALUE, true);
        int minStayDays = controller.getInteger("Minimum Stay Days", 1, Integer.MAX_VALUE, true);
        int maxStayDays = controller.getInteger("Maximum Stay Days", 1, Integer.MAX_VALUE, true);

        if (maxStayDays < minStayDays) {
            System.out.println("Error: Maximum Stay Days must be greater than Minimum Stay Days");
            return;
        }

        Listing listing = controller.getApplicationContext().getListingService().createListing(
                controller.getApplicationContext().getCurrentUser(),
                title,
                new Address(building, street, city, county, postCode),
                pricePerDay,
                maxGuests,
                minStayDays,
                maxStayDays
        );

        System.out.println("Listing has been successfully created! Renters will now be able to book your listing.");
        System.out.println("Listing ID: " + listing.getListingID());
    }


    private void searchListings() {
        String city = controller.getString("Filter by City (leave blank for none)");
        Double minPrice = controller.getDouble("Filter by min price (leave blank for none)", 1.0, Double.MAX_VALUE, false);
        Double maxPrice = controller.getDouble("Filter by max price (leave blank for none)", 1.0, Double.MAX_VALUE, false);
        String rawAmenities = controller.getString("Filter by Amenities (comma seperated, leave blank for none)");
        Set<String> amenities = Arrays.stream(rawAmenities.split(",")).map(String::trim).filter(
                s -> !s.isEmpty()).collect(Collectors.toSet()
        );

        ListingSearcher searcher = new BaseSearcher();
        if(!city.isBlank()) searcher = new LocationFilter(searcher, city);
        if(minPrice == null) minPrice = (double) 0;
        if(maxPrice == null) maxPrice = Double.MAX_VALUE;
        searcher = new PriceRangeFilter(searcher, minPrice, maxPrice);
        if(!amenities.isEmpty()) searcher = new AmenitiesFilter(searcher, amenities);


        List<Listing> results = controller.getApplicationContext().getListingService().searchListings(searcher);

        if (results.isEmpty()) {
            System.out.println("No listings found with those filters");
            return;
        }

        for(int i=1; i<=results.size(); i++) {
            Listing listing = results.get(i-1);
            DecimalFormat df = new DecimalFormat("#0.00");
            System.out.println("== " + i + ". " + listing.getTitle() + " ==\n" +
                    "| Address: " + listing.getAddress() + "\n" +
                    "| Price per Day: £" + df.format(listing.getPricePerDay()) + "\n" +
                    "| Max Guests: " + listing.getMaxGuests() + "\n" +
                    "| Minimum Stay: " + listing.getMinStayDays() + "\n" +
                    "| Maximum Stay: " + listing.getMaxStayDays())
            ;
            if (!listing.getAmenitiesFormatted().isEmpty()) {
                System.out.println("| Amenities: " + listing.getAmenitiesFormatted() + "\n");
            } else {
                System.out.println("| Amenities: None" + "\n");
            }
        }

        Integer choice = controller.getInteger("Enter number to book listing (leave blank to cancel)", 1, results.size(), false);

        if (choice == null) {
            return;
        }

        Listing selected = results.get(choice - 1);
        startBookingProcess(selected);
    }

    private void startBookingProcess(Listing listing) {
        System.out.println("\nBooking: " + listing.getTitle());

        LocalDate startDate = controller.getLocalDate("Start Date (YYYY-MM-DD), leave blank to cancel", false);
        if (startDate == null) {
            return;
        }

        LocalDate endDate = controller.getLocalDate("End Date (YYYY-MM-DD), leave blank to cancel: ", false);
        if (endDate == null) {
            return;
        }

        if (endDate.isBefore(startDate)) {
            System.out.println("Error: End Date must be after than Start Date");
            return;
        }

        try {
            Booking booking = controller.getApplicationContext().getBookingService().createBooking(
                    listing,
                    controller.getApplicationContext().getCurrentUser(),
                    startDate,
                    endDate
            );
            DecimalFormat df = new DecimalFormat("#0.00");
            System.out.println("\nYou have successfully created a booking!\n" +
                    "You may continue to payment once your booking has been accepted.\n\n" +
                    "| ID: " + booking.getBookingID() + "\n" +
                    "| Listing: " + booking.getListing() + "\n" +
                    "| Start: " + booking.getStartDate() + "\n" +
                    "| End: " + booking.getEndDate() + "\n" +
                    "| Total Price: " + df.format(booking.getTotalPrice()) + "\n"
            );
            controller.goBack();
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    private void viewMyListings() {
        Landlord landlord = (Landlord) controller.getApplicationContext().getCurrentUser();

        List<Listing> listings = controller.getApplicationContext().getListingService().getListingsByLandlord(landlord);

        if(listings.isEmpty()) {
            System.out.println("You have no listings");
            return;
        }

        for (int i=0; i<listings.size(); i++) {
            Listing listing = listings.get(i);
            DecimalFormat df = new DecimalFormat("#0.00");
            System.out.println("== " + (i+1) + ". " +  listing.getTitle() + " ==\n" +
                    "| Address: " + listing.getAddress() + "\n" +
                    "| Price per Day: £" + df.format(listing.getPricePerDay()) + "\n" +
                    "| Max Guests: " + listing.getMaxGuests()
            );

            if (!listing.getAmenitiesFormatted().isEmpty()) {
                System.out.println("| Amenities: " + listing.getAmenitiesFormatted() + "\n");
            } else {
                System.out.println("| Amenities: None" + "\n");
            }
        }


        Integer choice = controller.getInteger("Enter number to manage listing (type blank to cancel)", 1, listings.size(), false);

        if (choice == null) {
            return;
        }

        controller.navigateTo(new ManagingListingMenu(controller, listings.get(choice - 1)));
    }

}
