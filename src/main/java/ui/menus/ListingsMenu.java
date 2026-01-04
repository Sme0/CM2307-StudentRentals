package ui.menus;

import app.ApplicationContext;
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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ListingsMenu extends UIMenu {

    protected ListingsMenu(ApplicationContext applicationContext, MenuController controller) {
        super("Listings Menu", applicationContext, controller);
    }

    @Override
    public void buildOptions() {
        options.clear();
        User user = applicationContext.getCurrentUser();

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
        String title = controller.promptString("Title");
        String building = controller.promptString("Building");
        String street = controller.promptString("Street");
        String city = controller.promptString("City");
        String county = controller.promptString("County");
        String postCode = controller.promptString("Postcode");
        double pricePerDay = controller.promptDouble("Price per day");
        int maxGuests = controller.promptInt("Maximum Guests");
        int minStayDays = controller.promptInt("Minimum Stay Days");
        int maxStayDays = controller.promptInt("Maximum Stay Days");

        Listing listing = applicationContext.getListingService().createListing(
                applicationContext.getCurrentUser().getUserID(),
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
        String city = controller.promptString("Filter by City (leave blank for none)");
        Double minPrice = controller.promptDouble("Filter by min price (leave blank for none)");
        Double maxPrice = controller.promptDouble("Filter by max price (leave blank for none)");
        String rawAmenities = controller.promptString("Filter by Amenities (comma seperated, leave blank for none)");
        Set<String> amenities = Arrays.stream(rawAmenities.split(",")).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toSet());

        ListingSearcher searcher = new BaseSearcher();
        if(!city.isBlank()) searcher = new LocationFilter(searcher, city);
        if(minPrice == null) minPrice = (double) 0;
        if(maxPrice == null) maxPrice = Double.MAX_VALUE;
        searcher = new PriceRangeFilter(searcher, minPrice, maxPrice);
        if(!amenities.isEmpty()) searcher = new AmenitiesFilter(searcher, amenities);


        List<Listing> results = applicationContext.getListingService().searchListings(searcher);

        if (results.isEmpty()) {
            System.out.println("No listings found with those filters");
            return;
        }

        for(int i=1; i<=results.size(); i++) {
            Listing listing = results.get(i-1);
            System.out.println("== " + i + ". " + listing.getTitle() + " ==\n" +
                    "| Address: " + listing.getAddress() + "\n" +
                    "| Price per Day: £" + listing.getPricePerDay() + "\n" +
                    "| Max Guests: " + listing.getMaxGuests() + "\n");
        }

        while(true) {
            System.out.println("Enter number to book listing (or blank to cancel)");
            Integer choice = controller.promptInt(null);

            if (choice == null) {
                break;
            }

            if (choice < 1 || choice > results.size()) {
                System.out.println("Invalid choice");
                continue;
            }

            Listing selected = results.get(choice - 1);
            startBookingProcess(selected);
            break;
        }
    }

    private void startBookingProcess(Listing listing) {
        System.out.println("\nBooking: " + listing.getTitle());

        LocalDate startDate = LocalDate.parse(controller.promptString("Start Date (YYYY-MM-DD): "));
        LocalDate endDate = LocalDate.parse(controller.promptString("End Date (YYYY-MM-DD): "));

        try {
            Booking booking = applicationContext.getBookingService().createBooking(
                    listing.getListingID(),
                    applicationContext.getCurrentUser().getUserID(),
                    startDate,
                    endDate
            );
            System.out.println("Booking has been created! You may continue to payment once the booking has been accepted");
            System.out.println("Booking ID: " + booking.getBookingID());
            controller.goBack();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    private void viewMyListings() {
        Landlord landlord = (Landlord) applicationContext.getCurrentUser();

        List<Listing> listings = new ArrayList<>(applicationContext.getListingService().getListingsByLandlord(landlord.getUserID()).values());

        if(listings.isEmpty()) {
            System.out.println("You have no listings");
            return;
        }

        for (int i=0; i<listings.size(); i++) {
            Listing listing = listings.get(i);
            System.out.println("== " + (i+1) + ". " +  listing.getTitle() + " ==\n" +
                    "| Address: " + listing.getAddress() + "\n" +
                    "| Price per Day: £" + listing.getPricePerDay() + "\n" +
                    "| Max Guests: " + listing.getMaxGuests() + "\n");
        }

        while(true) {
            Integer choice = controller.promptInt("Enter number to manage listing (or blank to cancel)");

            if (choice == null) {
                return;
            }

            if (choice < 1 ||  choice > listings.size()) {
                System.out.println("Invalid choice");
                continue;
            }

            controller.navigateTo(new ManagingListingMenu(applicationContext, controller, listings.get(choice - 1)));
            break;
        }
    }



}
