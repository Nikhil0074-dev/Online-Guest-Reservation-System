package main.service;

import main.dao.UserDAO;
import main.model.User;

public class AuthService {
    private UserDAO userDAO = new UserDAO();

    public User login(String email, String password) {
        User user = userDAO.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public boolean register(User user) {
        User existing = userDAO.findByEmail(user.getEmail());
        if (existing != null) {
            return false; // Email already exists
        }
        userDAO.save(user);
        return true;
    }

    public boolean isAdmin(User user) {
        return "admin".equals(user.getRole());
    }
}

