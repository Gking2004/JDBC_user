import auth.controller.AuthController;
import controller.StudentController;
import io.javalin.Javalin;
import service.StudentService;

public class App {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(7001);

        // Inizializza i servizi e i controller
        StudentService studentService = new StudentService();
        StudentController studentController = new StudentController(studentService);
        AuthController authController = new AuthController();

        // Registra le rotte dai controller
        studentController.registerRoutes(app);
        authController.registerRoutes(app);
    }
}
