package ui.menus;

import app.ApplicationContext;
import listings.Listing;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;

public class ManagingListingMenu extends UIMenu {

    private final Listing listing;

    protected ManagingListingMenu(ApplicationContext applicationContext, MenuController controller, Listing listing) {
        super("Managing Listing", applicationContext, controller);
        this.listing = listing;
    }

    @Override
    public void buildOptions() {
        options.clear();

        System.out.println("== " + listing.getTitle() + " ==\n" +
                "| Address: " + listing.getAddress() + "\n" +
                "| Price per Day: £" + listing.getPricePerDay() + "\n" +
                "| Max Guests: " + listing.getMaxGuests() + "\n");

        options.add(new UIOption("Delete Listing", this::deleteListing));
        options.add(new UIOption("Back", () -> controller.goBack()));
    }

    private void deleteListing(){
        applicationContext.getListingService().deleteListing(
                listing.getListingID(),
                applicationContext.getCurrentUser()
        );

        System.out.println("Listing has been deleted");
        controller.goBack();
    }
}
