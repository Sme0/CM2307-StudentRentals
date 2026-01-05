package ui.menus;

import exceptions.UserNotFoundException;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;
import users.User;
import users.UserRole;

public class AccountMenu extends UIMenu {

    protected AccountMenu(MenuController controller) {
        super("Account Menu", controller);
    }

    @Override
    public void buildOptions() {
        options.clear();
        if (controller.getApplicationContext().isLoggedIn()) {
            options.add(new UIOption("View Profile", () -> {
                User user = controller.getApplicationContext().getCurrentUser();
                System.out.println("Profile Details: ");
                System.out.println("First name: " + user.getFirstName());
                System.out.println("Last name: " + user.getLastName());
                System.out.println("Email address: " + user.getEmailAddress());
                System.out.println("Phone number: " + user.getPhoneNumber());
                System.out.println("Role: " + user.getRole());
            }));
            options.add(new UIOption("Logout", () -> {
                controller.getApplicationContext().logout();
                System.out.println("Successfully logged out");
                controller.goBack();
            }));
        } else {
            options.add(new UIOption("Create Account", () -> {

                System.out.println("Select role: ");
                System.out.println("1. Renter");
                System.out.println("2. Landlord");
                int roleChoice = controller.promptInt(null);
                UserRole role = roleChoice == 1 ? UserRole.RENTER : UserRole.LANDLORD;

                String firstName = controller.promptString("First name");
                String lastName = controller.promptString("Last name");
                String email = controller.promptString("Email");
                String password = controller.promptString("Password");
                String phoneNumber = controller.promptString("Phone number");

                User user = controller.getApplicationContext().getUserService().registerUser(
                        role,
                        firstName,
                        lastName,
                        email,
                        password,
                        phoneNumber
                );
                controller.getApplicationContext().login(user, password);
                System.out.println(controller.getApplicationContext().isLoggedIn());
                controller.goBack();
            }));
            options.add(new UIOption("Login", () -> {
                String email = controller.promptString("Email");
                String password = controller.promptString("Password");

                try {
                    User user = controller.getApplicationContext().getUserService().getUserByEmail(email);
                    controller.getApplicationContext().login(user, password);
                    System.out.println("Logged in as: " + user.getEmailAddress());
                    controller.goBack();
                } catch (IllegalArgumentException | UserNotFoundException e) {
                    System.out.println("Login failed: Email and password do not match");
                }
            }));
        }

        options.add(new UIOption("Back", () ->
                controller.goBack()));
    }
}
