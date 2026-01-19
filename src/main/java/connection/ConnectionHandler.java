package connection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/*
* Classe che gestisce la connessione al database
*
* Parametri in input (per il database): 
* - URL del database
* - Username
* - Password
* Non committare/pushare mai credenziali reali su repository pubblici 
 */
 import java.util.Properties;

public class ConnectionHandler {

    private static String DB_URL;
    private static String DB_USER;
    private static String DB_PASSWORD;

    static {
        Properties props = new Properties();
        try {
            props.load(ClassLoader.getSystemResourceAsStream("resources/application.properties"));
            DB_URL = props.getProperty("db.url");
            DB_USER = props.getProperty("db.user");
            DB_PASSWORD = props.getProperty("db.password");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

}