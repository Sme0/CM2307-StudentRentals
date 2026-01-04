package ui;

import app.ApplicationContext;

import java.util.ArrayList;
import java.util.List;

public abstract class UIMenu {

    private final String title;
    protected final List<UIOption> options = new ArrayList<>();
    protected ApplicationContext applicationContext;
    protected MenuController controller;

    protected UIMenu(String title, ApplicationContext applicationContext, MenuController controller) {
        this.applicationContext = applicationContext;
        this.controller = controller;
        this.title = title;
    }

    public abstract void buildOptions();

    public void display() {
        System.out.println("\n=== " + title + " ===");
        for (int i = 0; i < options.size(); i++) {
            System.out.println(i+1 + ". " + options.get(i).getLabel());
        }
    }

    public void select(int choice) {
        if (choice < 1 || choice > options.size()) {
            throw new IllegalArgumentException("Invalid choice");
        }

        options.get(choice-1).execute();
    }
}
