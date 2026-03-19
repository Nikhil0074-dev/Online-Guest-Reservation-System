package main.ui;

import main.model.User;
import main.service.AuthService;
import main.utils.Validation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginForm extends JFrame {
    private JTextField emailField;
    private JPasswordField passwordField;
    private AuthService authService = new AuthService();
    private Dashboard dashboard;

    public LoginForm() {
        setTitle("Hotel Reservation System - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        emailField = new JTextField(20);
        panel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        panel.add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(new LoginListener());
        panel.add(loginBtn, gbc);

        gbc.gridy++;
        JButton registerBtn = new JButton("Register New Account");
        registerBtn.addActionListener(e -> new RegisterForm(this).setVisible(true));
        panel.add(registerBtn, gbc);

        add(panel);
    }

    private class LoginListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            String emailError = Validation.getErrorMessage("email", email);
            if (emailError != null) {
                JOptionPane.showMessageDialog(LoginForm.this, emailError);
                return;
            }

            User user = authService.login(email, password);
            if (user != null) {
                dashboard = new Dashboard(user);
                dashboard.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(LoginForm.this, "Invalid email or password!");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}

