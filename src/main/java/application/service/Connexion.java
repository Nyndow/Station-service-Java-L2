package application.service;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Utility class for database connections.
 */
public class Connexion {

    private static final String CONFIG_FILE = "config.properties";
    private static String dbUrl;
    private static String dbUser;
    private static String dbPassword;

    static {
        loadConfig();
    }

    private static void loadConfig() {
        Properties props = new Properties();
        try (InputStream input = Connexion.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                // Fallback to hardcoded values if config not found
                dbUrl = "jdbc:mysql://localhost:4002/station";
                dbUser = "adminStation";
                dbPassword = "";
                return;
            }
            props.load(input);
            dbUrl = props.getProperty("db.url", "jdbc:mysql://localhost:4002/station");
            dbUser = props.getProperty("db.user", "adminStation");
            dbPassword = props.getProperty("db.password", "");
        } catch (IOException e) {
            // Fallback
            dbUrl = "jdbc:mysql://localhost:4002/station";
            dbUser = "adminStation";
            dbPassword = "";
        }
    }

    /**
     * Gets a database connection.
     *
     * @return A Connection object to the database.
     * @throws SQLException If a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(dbUrl, dbUser, dbPassword);
    }
}
