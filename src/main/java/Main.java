import app.ApplicationContext;
import services.UserService;
import users.User;
import users.UserRole;

public class Main {

    public static void main(String[] args) {
        ApplicationContext applicationContext = ApplicationContext.getInstance();
        UserService userService = applicationContext.getUserService();

        User user = userService.registerUser(
                UserRole.ADMIN,
                "Sam",
                "Tyler",
                "samtyler@email.com",
                "password",
                "+44 01666 822144",
                null);

        userService.deleteUser(user.getUserID(), user.getUserID());
    }

}
