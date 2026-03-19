package main.ui;

import main.model.User;
import main.service.AuthService;
import main.utils.Validation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class RegisterForm extends JDialog {
    private AuthService authService = new AuthService();
    private LoginForm parent;

    private JTextField nameField, emailField, phoneField, passwordField, confirmPasswordField;

    public RegisterForm(LoginForm parent) {
        super(parent, "Register", true);
        this.parent = parent;
        setSize(400, 400);
        setLocationRelativeTo(parent);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(new JLabel("Register New User", SwingConstants.CENTER), gbc);

        gbc.gridwidth = 1; gbc.gridy++;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(20);
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        panel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        panel.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        panel.add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Confirm Password:"), gbc);
        gbc.gridx = 1;
        confirmPasswordField = new JPasswordField(20);
        panel.add(confirmPasswordField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        JButton registerBtn = new JButton("Register");
        registerBtn.addActionListener(createRegisterListener());
        panel.add(registerBtn, gbc);

        gbc.gridy++;
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());
        panel.add(cancelBtn, gbc);

        add(panel);
    }

    private ActionListener createRegisterListener() {
        return e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            String confirm = new String(confirmPasswordField.getPassword()).trim();

            if (!password.equals(confirm)) {
                JOptionPane.showMessageDialog(this, "Passwords don't match!");
                return;
            }

            String emailError = Validation.getErrorMessage("email", email);
            String phoneError = Validation.getErrorMessage("phone", phone);
            String passwordError = Validation.getErrorMessage("password", password);

            if (emailError != null) {
                JOptionPane.showMessageDialog(this, emailError);
                return;
            }
            if (phoneError != null) {
                JOptionPane.showMessageDialog(this, phoneError);
                return;
            }
            if (passwordError != null) {
                JOptionPane.showMessageDialog(this, passwordError);
                return;
            }

            User user = new User(name, email, password, phone, "user");
            if (authService.register(user)) {
                JOptionPane.showMessageDialog(this, "Registration successful! Please login.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Email already exists!");
            }
        };
    }
}

