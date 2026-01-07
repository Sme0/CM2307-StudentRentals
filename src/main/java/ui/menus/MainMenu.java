package ui.menus;

import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;

/**
 * Subclass of {@link UIMenu} for the main menu.
 */
public class MainMenu extends UIMenu {

    public MainMenu(MenuController controller) {
        super("Main Menu", controller);
    }

    @Override
    public void buildOptions() {
        options.clear();
        if (controller.getApplicationContext().isLoggedIn()) {
            options.add(new UIOption("Listings", () ->
                    controller.navigateTo(new ListingsMenu(controller))));
            options.add(new UIOption("Bookings", () ->
                    controller.navigateTo(new BookingsMenu(controller))));
        }

        options.add(new UIOption("Account", () ->
                controller.navigateTo(new AccountMenu(controller))));
        options.add(new UIOption("Exit", () -> System.exit(0)));
    }
}
