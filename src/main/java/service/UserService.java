package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.mindrot.jbcrypt.BCrypt;

import connection.ConnectionHandler;
import model.User;

public class UserService {

    public List<User> getAllUsers() {
        ConnectionHandler connectionHandler = new ConnectionHandler();
        List<User> users = new ArrayList<>();
        try(Connection conn = connectionHandler.getConnection()){
            if(conn != null){
            System.out.println("Connessione al database avvenuta con successo!");
                String query = "SELECT id, username, email,password, birthday, registrationDate FROM User_demo";
                try (PreparedStatement psDemoQuery = conn.prepareStatement(query)) {
                     ResultSet rs = psDemoQuery.executeQuery();
                     while (rs.next()) {
                        int id = rs.getInt("id");
                        String username = rs.getString("username");
                        String email = rs.getString("email");
                        String password = rs.getString("password");
                        LocalDate birthday = LocalDate.parse(rs.getString("birthday"));
                        users.add(new User(id, username, email,password, birthday));
                     } 
                } catch (SQLException e) {
                    e.printStackTrace();

                }
            } else {
                System.out.println("Connessione al database fallita!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }

    public boolean checkPassword(User user, String password) {
        return BCrypt.checkpw(password, user.getPassword());
    }

    public void addUser(String username, String email, String password, LocalDate birthday) {
        ConnectionHandler connectionHandler = new ConnectionHandler();
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        try (Connection conn = connectionHandler.getConnection()) {
            if (conn != null) {
                System.out.println("Connessione al database avvenuta con successo!");
                String insertQuery = "INSERT INTO User_demo (username, email, password, birthday, registrationDate) VALUES (?, ?, ?, ?, NOW())";
                try (PreparedStatement psInsert = conn.prepareStatement(insertQuery)) {
                    psInsert.setString(1, username);
                    psInsert.setString(2,  email);
                    psInsert.setString(3, hashedPassword);
                    psInsert.setObject(4, birthday);
                    psInsert.executeUpdate();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Connessione al database fallita!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeUser(String email) {
        ConnectionHandler connectionHandler = new ConnectionHandler();
        try (Connection conn = connectionHandler.getConnection()) {
            if (conn != null) {
                System.out.println("Connessione al database avvenuta con successo!");
                String deleteQuery = "DELETE FROM User_demo WHERE email = ?";
                try (PreparedStatement psDelete = conn.prepareStatement(deleteQuery)) {
                    psDelete.setString(1, email);
                    psDelete.executeUpdate();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Connessione al database fallita!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
