package main.ui;

import main.model.Reservation;
import main.model.Room;
import main.model.User;
import main.service.BookingService;
import main.utils.DateUtils;
import main.utils.Validation;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class BookingForm extends JPanel {
    private Dashboard dashboard;
    private User currentUser;
    private BookingService bookingService;
    private JTextField checkInField, checkOutField;
    private JList<String> roomList;
    private DefaultListModel<String> roomModel;

    public BookingForm(Dashboard dashboard, User user) {
        this.dashboard = dashboard;
        this.currentUser = user;
        this.bookingService = dashboard.getBookingService();
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JPanel searchPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0; gbc.gridy = 0;
        searchPanel.add(new JLabel("Check-in (yyyy-MM-dd):"), gbc);
        gbc.gridx = 1;
        checkInField = new JTextField(12);
        searchPanel.add(checkInField, gbc);

        gbc.gridx = 2; gbc.gridy = 0;
        searchPanel.add(new JLabel("Check-out:"), gbc);
        gbc.gridx = 3;
        checkOutField = new JTextField(12);
        searchPanel.add(checkOutField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 4;
        JButton searchBtn = new JButton("Search Available Rooms");
        searchBtn.addActionListener(e -> searchRooms());
        searchPanel.add(searchBtn, gbc);

        add(searchPanel, BorderLayout.NORTH);

        roomModel = new DefaultListModel<>();
        roomList = new JList<>(roomModel);
        roomList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(roomList), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton bookBtn = new JButton("Book Selected Room");
        bookBtn.addActionListener(e -> bookRoom());
        buttonPanel.add(bookBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void searchRooms() {
        String checkInStr = checkInField.getText().trim();
        String checkOutStr = checkOutField.getText().trim();

        String dateError = Validation.getErrorMessage("date", checkInStr);
        if (dateError != null || !checkInStr.equals(checkOutStr)) {
            dateError = Validation.getErrorMessage("date", checkOutStr);
            JOptionPane.showMessageDialog(this, dateError != null ? dateError : "Invalid date range.");
            return;
        }

        LocalDate checkIn = DateUtils.parseDate(checkInStr);
        LocalDate checkOut = DateUtils.parseDate(checkOutStr);
        if (!DateUtils.isValidDateRange(checkIn, checkOut)) {
            JOptionPane.showMessageDialog(this, "Check-out must be after check-in.");
            return;
        }

        List<Room> available = bookingService.searchAvailableRooms(checkInStr, checkOutStr);
        roomModel.clear();
        if (available.isEmpty()) {
            roomModel.addElement("No rooms available");
        } else {
            for (Room room : available) {
                roomModel.addElement(room.toString());
            }
        }
    }

    private void bookRoom() {
        if (roomList.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Please select a room.");
            return;
        }

        // Parse room ID from selection (simplified - in real, use custom list renderer or map)
        String selected = roomList.getSelectedValue();
        // Assume roomId from first part or map - simplified logic
        int roomId = roomList.getSelectedIndex() + 1; // Dummy, improve with real parsing

        LocalDate checkIn = DateUtils.parseDate(checkInField.getText());
        LocalDate checkOut = DateUtils.parseDate(checkOutField.getText());
        Reservation reservation = new Reservation(currentUser.getUserId(), roomId, checkIn, checkOut, 0);
        reservation.setStatus("confirmed");

        if (bookingService.bookRoom(reservation)) {
            JOptionPane.showMessageDialog(this, "Booking confirmed!");
            dashboard.repaint(); // Refresh bookings tab
        } else {
            JOptionPane.showMessageDialog(this, "Booking failed.");
        }
    }
}

