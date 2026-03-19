package main.ui;

import main.dao.RoomDAO;
import main.dao.UserDAO;
import main.model.Reservation;
import main.model.Room;
import main.model.User;
import main.service.BookingService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminPanel extends JPanel {
    private BookingService bookingService = new BookingService();
    private RoomDAO roomDAO = new RoomDAO();
    private UserDAO userDAO = new UserDAO();

    public AdminPanel(Dashboard dashboard) {
        setLayout(new BorderLayout());

        JTabbedPane adminTabs = new JTabbedPane();
        adminTabs.addTab("All Bookings", createBookingsPanel());
        adminTabs.addTab("Manage Rooms", createRoomsPanel());
        adminTabs.addTab("Users", createUsersPanel());

        add(adminTabs, BorderLayout.CENTER);
    }

    private JPanel createBookingsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        List<Reservation> bookings = bookingService.getAllBookings();
        StringBuilder html = new StringBuilder("<html><body><h3>All Bookings</h3>");
        if (bookings.isEmpty()) {
            html.append("No bookings.");
        } else {
            for (Reservation r : bookings) {
                html.append("<p>").append(r).append("</p>");
            }
        }
        html.append("</body></html>");
        JEditorPane textPane = new JEditorPane("text/html", html.toString());
        textPane.setEditable(false);
        panel.add(new JScrollPane(textPane), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createRoomsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        List<Room> rooms = roomDAO.getAllRooms();
        StringBuilder html = new StringBuilder("<html><body><h3>Rooms</h3>");
        for (Room room : rooms) {
            html.append("<p>").append(room).append("</p>");
        }
        JEditorPane textPane = new JEditorPane("text/html", html.toString());
        textPane.setEditable(false);
        panel.add(new JScrollPane(textPane), BorderLayout.CENTER);

        // Add room button (basic)
        JButton addRoomBtn = new JButton("Add Room");
        addRoomBtn.addActionListener(e -> {
            // Simple dialog
            String type = JOptionPane.showInputDialog("Room Type (Single/Double/Deluxe):");
            String priceStr = JOptionPane.showInputDialog("Price:");
            // In full impl, save to DB
            JOptionPane.showMessageDialog(this, "Add feature coming soon.");
        });
        panel.add(addRoomBtn, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        List<User> users = userDAO.getAllUsers();
        StringBuilder html = new StringBuilder("<html><body><h3>Users</h3>");
        for (User user : users) {
            html.append("<p>").append(user).append("</p>");
        }
        JEditorPane textPane = new JEditorPane("text/html", html.toString());
        textPane.setEditable(false);
        panel.add(new JScrollPane(textPane), BorderLayout.CENTER);
        return panel;
    }
}

