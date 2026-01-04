package ui.menus;

import app.ApplicationContext;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;

public class MainMenu extends UIMenu {

    public MainMenu(ApplicationContext applicationContext, MenuController controller) {
        super("Main Menu", applicationContext, controller);
    }

    @Override
    public void buildOptions() {
        options.clear();
        if (applicationContext.isLoggedIn()) {
            options.add(new UIOption("Listings", () ->
                    controller.navigateTo(new ListingsMenu(applicationContext, controller))));
            options.add(new UIOption("Bookings", () ->
                    controller.navigateTo(new BookingsMenu(applicationContext, controller))));
        }

        options.add(new UIOption("Account", () ->
                controller.navigateTo(new AccountMenu(applicationContext, controller))));
        options.add(new UIOption("Exit", () -> System.exit(0)));
    }
}
