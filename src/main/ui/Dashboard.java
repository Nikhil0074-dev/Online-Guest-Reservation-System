package main.ui;

import main.model.Reservation;
import main.model.Room;
import main.model.User;
import main.service.AuthService;
import main.service.BookingService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Dashboard extends JFrame {
    private User currentUser;
    private AuthService authService;
    private BookingService bookingService;
    private JTabbedPane tabbedPane;

    public Dashboard(User user) {
        this.currentUser = user;
        this.authService = new AuthService();
        this.bookingService = new BookingService();
        initComponents();
    }

    private void initComponents() {
        setTitle("Dashboard - " + currentUser.getName());
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        if (authService.isAdmin(currentUser)) {
            tabbedPane.addTab("Admin Panel", new AdminPanel(this));
        }

        tabbedPane.addTab("Book Room", new BookingForm(this, currentUser));
        tabbedPane.addTab("My Bookings", createMyBookingsPanel());

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(logoutBtn, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createMyBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Your Bookings:", SwingConstants.CENTER);
        panel.add(label, BorderLayout.NORTH);

        List<Reservation> bookings = bookingService.getUserBookings(currentUser.getUserId());
        StringBuilder html = new StringBuilder("<html><body>");
        if (bookings.isEmpty()) {
            html.append("<h3>No bookings found.</h3>");
        } else {
            for (Reservation r : bookings) {
                html.append("<p>").append(r).append("<br>");
                if ("pending".equals(r.getStatus()) || "confirmed".equals(r.getStatus())) {
                    html.append(" <button onclick='cancel(").append(r.getReservationId()).append(")'>Cancel</button>");
                }
                html.append("</p>");
            }
        }
        html.append("</body></html>");
        JEditorPane textPane = new JEditorPane("text/html", html.toString());
        textPane.setEditable(false);
        panel.add(new JScrollPane(textPane), BorderLayout.CENTER);

        return panel;
    }

    // Simplified - in full impl, use table and real cancel button
    public BookingService getBookingService() { return bookingService; }
    public User getCurrentUser() { return currentUser; }
}

