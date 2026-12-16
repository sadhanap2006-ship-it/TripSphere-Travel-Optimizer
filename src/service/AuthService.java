
package service;

import dao.UserDAO;
import model.User;

public class AuthService {

    private UserDAO userDAO;

    public AuthService() {
        userDAO = new UserDAO();
    }

    // REGISTER NEW USER

    public String register(
            String fullName,
            String username,
            String email,
            String password) {

        if (fullName == null || fullName.trim().isEmpty()
                || username == null || username.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            return "All fields are required.";
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            return "Please enter a valid email address.";
        }

        if (password.length() < 8) {
            return "Password must contain at least 8 characters.";
        }

        if (userDAO.userExists(username, email)) {
            return "Username or email already exists.";
        }

        try {
            String passwordHash =
                    PasswordUtil.hashPassword(password);

            boolean registered = userDAO.registerUser(
                    fullName,
                    username,
                    email,
                    passwordHash
            );

            if (registered) {
                return "Registration successful!";
            }

            return "Registration failed. Please try again.";

        } catch (Exception e) {
            System.out.println("Registration error: " + e.getMessage());
            return "Something went wrong during registration.";
        }
    }


    // LOGIN EXISTING USER

    public User login(String username, String password) {

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }

        try {
            User user = userDAO.getUserByUsername(username);

            if (user == null) {
                return null;
            }

            if (!user.getStatus().equals("ACTIVE")) {
                return null;
            }

            boolean validPassword = PasswordUtil.verifyPassword(
                    password,
                    user.getPasswordHash()
            );

            if (validPassword) {
                return user;
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return null;
    }
}
