package ui;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class representing a UI menu.
 * Subclass must implements {@link #buildOptions()} to define menu options.
 */
public abstract class UIMenu {

    private final String title;
    protected final List<UIOption> options = new ArrayList<>();
    protected MenuController controller;

    /**
     * Constructs a UIMenu with its title and controller
     *
     * @param title the title of the menu
     * @param controller the menu controller managing this menu
     */
    protected UIMenu(String title, MenuController controller) {
        this.controller = controller;
        this.title = title;
    }

    /**
     * Builds and populates the list of menu options.
     * Subclasses must implement this method to define their options.
     */
    public abstract void buildOptions();

    /**
     * Displays the menu title and all available options to the user.
     */
    public void display() {
        System.out.println("\n=== " + title + " ===");
        for (int i = 0; i < options.size(); i++) {
            System.out.println(i+1 + ". " + options.get(i).getLabel());
        }
    }

    /**
     * Executes the {@link Runnable} associated with the selected option.
     *
     * @param choice the user's selected option (1-based index)
     * @throws IllegalArgumentException if the choice is out of range
     */
    public void select(int choice) {
        if (choice < 1 || choice > options.size()) {
            throw new IllegalArgumentException("Invalid input");
        }

        options.get(choice-1).execute();
    }

}
