package service;

import dao.UserDAO;
import model.User;

import java.sql.SQLException;

public class AuthService {
    private UserDAO userDAO = new UserDAO();

    public String register(String username, String password) {
        if (username == null || username.trim().isEmpty()) {
            return "Username cannot be empty.";
        }
        if (password == null || password.length() < 4) {
            return "Password must be at least 4 characters.";
        }
        try {
            if (userDAO.usernameExists(username.trim())) {
                return "Username already exists.";
            }
            User user = new User(username.trim(), password);
            if (userDAO.register(user)) {
                return "SUCCESS";
            }
            return "Registration failed. Please try again.";
        } catch (SQLException e) {
            return "Database error: " + e.getMessage();
        }
    }

    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null) {
            return null;
        }
        try {
            return userDAO.login(username.trim(), password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
