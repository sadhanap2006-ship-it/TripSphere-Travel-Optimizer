
package dao;

import database.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // REGISTER NEW USER

    public boolean registerUser(
            String fullName,
            String username,
            String email,
            String passwordHash) {

        String sql = "INSERT INTO users "
                + "(full_name, username, email, password_hash, role, status) "
                + "VALUES (?, ?, ?, ?, 'USER', 'ACTIVE')";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            if (connection == null) {
                return false;
            }

            statement.setString(1, fullName);
            statement.setString(2, username);
            statement.setString(3, email);
            statement.setString(4, passwordHash);

            return statement.executeUpdate() > 0;

        } catch (Exception e) {

            System.out.println("Registration failed: " + e.getMessage());
            return false;
        }
    }

    // CHECK WHETHER USERNAME OR EMAIL ALREADY EXISTS

    public boolean userExists(String username, String email) {

        String sql = "SELECT user_id FROM users "
                + "WHERE username = ? OR email = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            if (connection == null) {
                return true;
            }

            statement.setString(1, username);
            statement.setString(2, email);

            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }

        } catch (Exception e) {

            System.out.println("User check failed: " + e.getMessage());
            return true;
        }
    }

    // FIND USER BY USERNAME

    public User getUserByUsername(String username) {

        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection connection = DBConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            if (connection == null) {
                return null;
            }

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return new User(
                            result.getInt("user_id"),
                            result.getString("full_name"),
                            result.getString("username"),
                            result.getString("email"),
                            result.getString("password_hash"),
                            result.getString("role"),
                            result.getString("status"));
                }
            }

        } catch (Exception e) {

            System.out.println("User retrieval failed: " + e.getMessage());
        }

        return null;
    }
}
