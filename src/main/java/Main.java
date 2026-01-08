import app.ApplicationContext;
import ui.MenuController;
import ui.UIMenu;
import ui.menus.MainMenu;


public class Main {

    public static void main(String[] args) {
        ApplicationContext applicationContext = ApplicationContext.getInstance();
        applicationContext.generateSampleData();

        MenuController menuController = new MenuController(applicationContext);
        UIMenu mainMenu = new MainMenu(menuController);
        menuController.start(mainMenu);
    }
}
