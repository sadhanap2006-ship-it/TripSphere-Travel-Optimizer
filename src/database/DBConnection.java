
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = setting("TRIPSPHERE_DB_URL", "jdbc:mysql://localhost:3306/tripsphere");
    private static final String USER = setting("TRIPSPHERE_DB_USER", "root");
    private static final String PASSWORD = setting("TRIPSPHERE_DB_PASSWORD", null);

    private static String setting(String key, String fallback) {
        String value = System.getenv(key);
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }

    public static Connection getConnection() {

        if (PASSWORD == null) {
            System.out.println("Database password is not configured. Set TRIPSPHERE_DB_PASSWORD.");
            return null;
        }

        try {
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Database connected successfully!");

            return con;

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

            return null;
        }
    }
}
