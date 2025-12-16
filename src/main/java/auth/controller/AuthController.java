package auth.controller;

import auth.util.JwtUtil;
import io.javalin.Javalin;
import io.javalin.http.Context;

public class AuthController {

    // Rotta per login, cioè per ottenere il JWT token
    public void registerRoutes(Javalin app) {
        app.post("/login", this::login);
    }

    public void login(Context ctx) {
        try {
            String username = ctx.formParam("username");
            String password = ctx.formParam("password");

            // Esempio di autenticazione hardcoded (da sostituire con un vero servizio di autenticazione)
            if ("username".equals(username) && "password".equals(password)) {
                String token = JwtUtil.generateToken(username);
                ctx.json(new TokenResponse(token));
            } else {
                ctx.status(401).result("Invalid credentials");
            }
        } catch (Exception e) {
            ctx.status(400).result("Invalid request");
        }
    }

    private static class TokenResponse {
        public final String token;

        public TokenResponse(String token) {
            this.token = token;
        }
    }
}
