package ui.menus;

import exceptions.UserNotFoundException;
import ui.MenuController;
import ui.UIMenu;
import ui.UIOption;
import users.User;
import users.UserRole;

/**
 * Subclass of {@link UIMenu} specifically for account based actions.
 */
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
                System.out.println("\n== Profile Details ==");
                System.out.println("| First name: " + user.getFirstName());
                System.out.println("| Last name: " + user.getLastName());
                System.out.println("| Email address: " + user.getEmailAddress());
                System.out.println("| Phone number: " + user.getPhoneNumber());
                System.out.println("| Role: " + user.getRole() + "\n");
            }));
            options.add(new UIOption("Logout", () -> {
                controller.getApplicationContext().logout();
                System.out.println("Successfully logged out");
                controller.goBack();
            }));
        } else {
            options.add(new UIOption("Create Account", () -> {

                int roleChoice = controller.getInteger(
                        "Select Role: \n1. Renter\n2. Landlord", 1, 2, true);
                UserRole role = roleChoice == 1 ? UserRole.RENTER : UserRole.LANDLORD;

                String firstName = controller.getString("First name");
                String lastName = controller.getString("Last name");
                String email = controller.getString("Email");
                String password = controller.getString("Password");
                String phoneNumber = controller.getString("Phone number");

                User user = controller.getApplicationContext().getUserService().registerUser(
                        role,
                        firstName,
                        lastName,
                        email,
                        password,
                        phoneNumber
                );
                controller.getApplicationContext().login(user, password);
                System.out.println("\nWelcome to StudentRentals!\n" +
                        "Your account has been created successfully!\n\n" +
                        "Name: " + user.getFullName() + "\n" +
                        "Email: " + user.getEmailAddress() + "\n" +
                        "Role: " + user.getRole().toString() + "\n"
                );
                controller.goBack();
            }));
            options.add(new UIOption("Login", () -> {
                String email = controller.getString("Email");
                String password = controller.getString("Password");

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
