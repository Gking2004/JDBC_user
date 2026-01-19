import auth.controller.AuthController;
import controller.UserController;
import io.javalin.Javalin;
import service.UserService;


public class App {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(7001);
        app.before(ctx -> {
            ctx.header("Access-Control-Allow-Origin", "*"); // permette tutte le origini
            ctx.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
            ctx.header("Access-Control-Allow-Headers", "Content-Type,Authorization");
        });
        app.options("/*", ctx -> ctx.status(204));
        // Inizializza i servizi e i controller
        UserService userService = new UserService();
        UserController userController = new UserController(userService);
        AuthController authController = new AuthController(userService);
        // Registra le rotte dai controller
        userController.registerRoutes(app);
        authController.registerRoutes(app);
    }
}
