package auth.controller;
import java.time.LocalDate;
import java.util.Map;

import auth.util.JwtUtil;
import io.javalin.Javalin;
import io.javalin.http.Context;
import model.User;
import service.UserService;
public class AuthController {
    private UserService validUsers;

    public AuthController(UserService validUsers){
        this.validUsers = validUsers;
    }

    public void registerRoutes(Javalin app) {
        app.post("/login", this::login);
        app.post("/register", this::registerUser);
        app.get("/user", this::getUser);
        app.delete("/user", this::deleteUser);
    }

public void login(Context ctx) {
    try {
       String contentType = ctx.contentType();
        String email;
        String password;
        if (contentType != null && contentType.contains("application/json")) {
            Map<String, String> body = ctx.bodyAsClass(Map.class);
            email = body.get("email");
            password = body.get("password");
        } else {
            email = ctx.formParam("email");
            password = ctx.formParam("password");
        }
        if (email == null || password == null) {
            ctx.status(400).result("Email and password must be provided");
            return;
        }
        User user = validUsers.getAllUsers().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElse(null);

        if (user != null && validUsers.checkPassword(user, password)) {

            String token = JwtUtil.generateToken(user.getEmail());

            ctx.status(200).json(
                Map.of(
                    "token", token,
                    "email", user.getEmail()
                )
            );

        } else {
            ctx.status(401).result("Invalid credentials");
        }

    } catch (Exception e) {
        e.printStackTrace();
        ctx.status(500).result("Internal server error");
    }
}


public void registerUser(Context ctx) {
    try {
        String contentType = ctx.contentType();
        String username;
        String email;
        String password;
        LocalDate birthday;
        if (contentType != null && contentType.contains("application/json")) {
            Map<String, String> body = ctx.bodyAsClass(Map.class);
            username = body.get("username");
            email = body.get("email");
            password = body.get("password");
            birthday = LocalDate.parse(body.get("birthday"));
        } else {
            username = ctx.formParam("username");
            email = ctx.formParam("email");
            password = ctx.formParam("password");
            birthday = LocalDate.parse(ctx.formParam("birthday"));
        }
        if (username == null || email == null || password == null || birthday == null) {
            ctx.status(400).result("All fields must be provided");
            return;
        }

        boolean userExists = validUsers.getAllUsers().stream()
                .anyMatch(u -> u.getEmail().equals(email));

        if (userExists) {
            ctx.status(409).result("User already exists");
            return;
        }

        validUsers.addUser(username, email, password, birthday);
        ctx.status(201).result("User registered successfully");

    } catch (Exception e) {
        e.printStackTrace();
        ctx.status(500).result("Internal server error");
    }
    
}

public void getUser(Context ctx) {
    String email = ctx.header("email");
    if (email == null) {
        ctx.status(401).result("Unauthorized");
        return;
    }
    User user = validUsers.getAllUsers().stream()
            .filter(u -> u.getEmail().equals(email))
            .findFirst()
            .orElse(null);
    if (user == null) {
        ctx.status(404).result("User not found");
        return;
    }
    ctx.json(user);
}


public void deleteUserTest(Context ctx) {
    String email = ctx.header("email");
    System.out.println("Deleting user with email: " + email);
    if (email == null) {
        ctx.status(401).result("Unauthorized");
        return;
    }
    boolean removed = validUsers.getAllUsers().removeIf(u -> u.getEmail().equals(email));
    if (removed) {
        ctx.status(200).result("User deleted successfully");
    } else {
        ctx.status(404).result("User not found");
    }
}

public void deleteUser(Context ctx) {
    String email = ctx.header("email");  // Legge dal header
    if (email == null) {
        ctx.status(401).result("Unauthorized");
        return;
    }

    User user = validUsers.getAllUsers().stream()
            .filter(u -> u.getEmail().equals(email))
            .findFirst()
            .orElse(null);

    if (user == null) {
        ctx.status(404).result("User not found");
        return;
    }

    validUsers.removeUser(email);
    ctx.status(200).result("User deleted");
}
}
