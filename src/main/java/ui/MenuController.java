package ui;

import app.ApplicationContext;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import java.util.Stack;

/**
 * Controls the navigation and interaction between different UI menus.
 * Handles user input, menu navigation and various utility methods for reading types of input.
 */
public class MenuController {

    private final Scanner scanner = new Scanner(System.in);
    private final Stack<UIMenu> menuStack = new Stack<>();
    private final ApplicationContext applicationContext;

    /**
     * Constructs a MenuController with the given application context.
     *
     * @param applicationContext the application context to be used by menus
     */
    public MenuController(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    /**
     * Returns the application context.
     *
     * @return the application context
     */
    public ApplicationContext getApplicationContext() {
        return applicationContext;
    }

    /**
     * Starts the menu navigation with the specified initial menu.
     *
     * @param menu the initial menu to display
     */
    public void start(UIMenu menu) {
        menuStack.push(menu);
        run();
    }

    /**
     * Navigates to the specified menu by pushing it onto the menu stack.
     *
     * @param menu the menu to navigate to
     */
    public void navigateTo(UIMenu menu) {
        menuStack.push(menu);
    }

    /**
     * Runs the menu navigation loop, handling user input and menu transitions.
     */
    private void run() {

        while (!menuStack.isEmpty()) {
            try {
                UIMenu currentMenu = menuStack.peek();
                currentMenu.buildOptions();
                currentMenu.display();

                int choice = getInteger("Choose option", 1, Integer.MAX_VALUE, true);

                currentMenu.select(choice);
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    /**
     * Navigates back to the previous menu if possible.
     * Pops the current menu from the stack if there is more than one menu.
     */
    public void goBack() {
        if (menuStack.size() > 1) {
            menuStack.pop();
        }
    }

    /**
     * Prompts the user for a string input.
     *
     * @param message the message to display to the user
     * @return the user's input as a string
     */
    public String getString(String message) {
        if (message != null) {System.out.println(message + ": ");}
        return scanner.nextLine();
    }

    /**
     * Prompts the user for a double input within the specified range.
     *
     * @param message the message to display to the user
     * @param minValue the minimum value
     * @param maxValue the maximum value
     * @param retry whether to retry on invalid input
     * @return the user's input as a Double, or null if input is blank and retry is false
     */
    public Double getDouble(String message, Double minValue, Double maxValue, boolean retry) {
        while(true) {
            String input = getString(message);
            if (input == null || input.isBlank()) {
                if(retry) {
                    System.out.println("Invalid input");
                    continue;
                }
                return null;
            }

            double choice;
            try {
                choice = Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
                continue;
            }

            if ((minValue != null && choice < minValue) || (maxValue != null && choice > maxValue)) {
                System.out.println("Invalid input");
                continue;
            }

            return choice;
        }
    }

    /**
     * Prompts the user for an integer input within the specified range.
     *
     * @param message the message to display to the user
     * @param minValue the minimum value
     * @param maxValue the maximum value
     * @param retry whether to retry on invalid input
     * @return the user's input as an Integer, or null if input is blank and retry is false
     */
    public Integer getInteger(String message, int minValue, int maxValue, boolean retry) {
        while(true) {
            String input = getString(message);
            if (input == null || input.isBlank()) {
                if(retry) {
                    System.out.println("Invalid input");
                    continue;
                }
                return null;
            }

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input");
                continue;
            }

            if (choice < minValue || choice > maxValue) {
                System.out.println("Invalid input");
                continue;
            }

            return choice;
        }
    }

    /**
     * Prompts the user for a date input (yyyy-MM-dd).
     *
     * @param message the message to display to the user
     * @param retry whether to retry on invalid input
     * @return the user's input as a LocalDate, or null if input is blank and retry is false
     */
    public LocalDate getLocalDate(String message, boolean retry) {
        while(true) {
            String input = getString(message);
            if (input == null || input.isBlank()) {
                if(retry) {
                    System.out.println("Invalid input");
                    continue;
                }
                return null;
            }

            LocalDate choice;
            try {
                choice = LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid input");
                continue;
            }

            return choice;
        }
    }
}
