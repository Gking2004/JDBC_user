package controller;

import io.javalin.Javalin;
import model.Student;
import service.StudentService;

import io.javalin.http.Context;
import java.util.List;

public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public void registerRoutes(Javalin app) {
        // Rotta non autenticata, non serve il token
        app.get("/students", this::getAllStudents);

        // Rotta autenticata, serve il token
        app.before("/students/authenticated", ctx -> new auth.middleware.JwtAuthMiddleware().handle(ctx));
        app.get("/students/authenticated", this::getAuthenticatedStudent);
    }

    public void getAllStudents(Context ctx) {
        List<Student> students = studentService.getAllStudents();
        ctx.json(students);
    }

    public void getAuthenticatedStudent(Context ctx) {
        String username = ctx.attribute("username");
        if (username == null) {
            ctx.status(401).result("Unauthorized");
            return;
        }
        ctx.result("Hello, " + username + ". Here is the list of students.");
    }
}

