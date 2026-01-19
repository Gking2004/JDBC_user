package controller;

import io.javalin.Javalin;
import model.User;
import service.UserService;
import auth.middleware.JwtAuthMiddleware;

import io.javalin.http.Context;
import java.util.List;

public class UserController {
    private final UserService userService;
    private final String base_path = "/users";

    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    public void heartbeat(Context ctx) {
        ctx.result("UserController is alive!");
    }

    public void registerRoutes(Javalin app) {
        // Rotta non autenticata, non serve il token
        app.get(base_path, this::getAllUsers);
        app.get(base_path+"/heartbeat", this::heartbeat);
        // Rotta autenticata, serve il token
        app.before(base_path+"/authenticated", ctx -> new JwtAuthMiddleware().handle(ctx));
        app.get(base_path+"/authenticated", this::getAuthenticatedUser);
    }

    public void getAllUsers(Context ctx) {
        List<User> users = userService.getAllUsers();
        ctx.json(users);
    }

    public void getAuthenticatedUser(Context ctx) {
        String email = ctx.attribute("email");
        if (email == null) {
            ctx.status(401).result("Unauthorized");
            return;
        }
        ctx.result("Hello, " + email + ". Here is the list of users.");
        getAllUsers(ctx);
    }
}

