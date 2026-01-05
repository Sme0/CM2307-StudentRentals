package ui;

import app.ApplicationContext;

import java.util.Scanner;
import java.util.Stack;

public class MenuController {

    private final Scanner scanner = new Scanner(System.in);
    private final Stack<UIMenu> menuStack = new Stack<>();
    private ApplicationContext applicationContext;

    public MenuController(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    public ApplicationContext getApplicationContext() {
        return applicationContext;
    }

    public void start(UIMenu menu) {
        menuStack.push(menu);
        run();
    }

    public void navigateTo(UIMenu menu) {
        menuStack.push(menu);
    }

    private void run() {

        while (!menuStack.isEmpty()) {
            try {
                UIMenu currentMenu = menuStack.peek();
                currentMenu.buildOptions();
                currentMenu.display();

                int choice = promptInt("Choose option");
                currentMenu.select(choice);
            } catch (Exception e) {
                System.out.println("Error: " + "Invalid input");
            }
        }
    }

    public void goBack() {
        if (menuStack.size() > 1) {
            menuStack.pop();
        }
    }

    public Integer promptInt(String message) {
        if (message != null) {System.out.println(message + ": ");}
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String promptString(String message) {
        if (message != null) {System.out.println(message + ": ");}
        return scanner.nextLine();
    }

    public Double promptDouble(String message) {
        if (message != null) {System.out.println(message + ": ");}
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
