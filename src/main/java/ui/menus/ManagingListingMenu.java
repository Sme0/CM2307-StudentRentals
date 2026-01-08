package ui.menus;

import listings.AvailabilityCalendar;
import listings.AvailabilityType;
import listings.Listing;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;

import java.text.DecimalFormat;
import java.time.LocalDate;

/**
 * Subclass of {@link UIMenu} specifically for managing listings as a landlord
 */
public class ManagingListingMenu extends UIMenu {

    private final Listing listing;

    protected ManagingListingMenu(MenuController controller, Listing listing) {
        super("Managing Listing", controller);
        this.listing = listing;
    }

    @Override
    public void buildOptions() {
        options.clear();

        DecimalFormat df = new DecimalFormat("#0.00");
        System.out.println("== " + listing.getTitle() + " ==\n" +
                "| Address: " + listing.getAddress() + "\n" +
                "| Price per Day: £" + df.format(listing.getPricePerDay()) + "\n" +
                "| Max Guests: " + listing.getMaxGuests() + "\n" +
                "| Minimum Stay: " + listing.getMinStayDays() + "\n" +
                "| Maximum Stay: " + listing.getMaxStayDays()
        );

        if (!listing.getAmenitiesFormatted().isEmpty()) {
            System.out.println("| Amenities: " + listing.getAmenitiesFormatted() + "\n");
        } else {
            System.out.println("| Amenities: None" + "\n");
        }

        options.add(new UIOption("Update Price", this::updatePricePerDay));
        options.add(new UIOption("Add Amenity", this::addAmenity));
        options.add(new UIOption("Remove Amenity", this::removeAmenity));
        options.add(new UIOption("Block Dates", this::blockDates));
        options.add(new UIOption("Unblock Date Range", this::unblockDates));
        options.add(new UIOption("Delete Listing", this::deleteListing));
        options.add(new UIOption("Back", () -> controller.goBack()));
    }

    private void deleteListing(){
        controller.getApplicationContext().getListingService().deleteListing(
                listing,
                controller.getApplicationContext().getCurrentUser()
        );

        System.out.println("Listing has been deleted");
        controller.goBack();
    }

    private void updatePricePerDay(){
        Double pricePerDay = controller.getDouble("Enter price per day (leave blank to cancel)", 1.0, Double.MAX_VALUE, false);
        if (pricePerDay == null) {
            return;
        }
        listing.setPricePerDay(pricePerDay);
    }

    private void addAmenity(){
        String amenity = controller.getString("Enter amenity (leave blank to cancel)");
        if(amenity == null || amenity.isEmpty()){
            return;
        }
        listing.addAmenity(amenity);
    }

    private void removeAmenity(){
        String amenity = controller.getString("Enter amenity (leave blank to cancel)");
        if(amenity == null || amenity.isEmpty()){
            return;
        }
        listing.removeAmenity(amenity);
    }

    private void blockDates() {

        LocalDate start = controller.getLocalDate("Enter start date (leave blank to cancel)", false);
        if (start == null) {
            return;
        }

        LocalDate end = controller.getLocalDate("Enter end date (leave blank to cancel)", false);
        if (end == null) {
            return;
        }

        if(end.isBefore(start)){
            System.out.println("Error: Start date must be before end date");
            return;
        }

        AvailabilityCalendar availabilityCalendar = listing.getAvailabilityCalendar();
        if(!availabilityCalendar.isAvailable(start, end)){
            System.out.println("Dates are not available");
            return;
        }
        availabilityCalendar.blockDates(start, end);
        System.out.println("Date range has been blocked. No new bookings can be placed inside this range.\n");
    }

    private void unblockDates() {
        LocalDate starting = controller.getLocalDate("Enter range start date (leave blank to cancel)", false);

        if (starting == null) {
            return;
        }

        AvailabilityCalendar availabilityCalendar = listing.getAvailabilityCalendar();
        try {
            availabilityCalendar.releaseDatesIfType(starting, AvailabilityType.BLOCKED);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }
        System.out.println("Date range has been unblocked. This does NOT affect confirmed bookings.\n");
    }
}
