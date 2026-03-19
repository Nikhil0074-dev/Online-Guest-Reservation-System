package main.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reservation {
    private int reservationId;
    private int userId;
    private int roomId;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalPrice;
    private String status; // pending, confirmed, cancelled

    public Reservation() {}

    public Reservation(int userId, int roomId, LocalDate checkIn, LocalDate checkOut, double totalPrice) {
        this.userId = userId;
        this.roomId = roomId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    // Getters and Setters
    public int getReservationId() { return reservationId; }
    public void setReservationId(int reservationId) { this.reservationId = reservationId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public LocalDate getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }

    public LocalDate getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCheckInFormatted() {
        return checkIn.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    public String getCheckOutFormatted() {
        return checkOut.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    public int getNights() {
        return (int) java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + reservationId +
                ", roomId=" + roomId +
                ", checkIn=" + getCheckInFormatted() +
                ", checkOut=" + getCheckOutFormatted() +
                ", status='" + status + '\'' +
                '}';
    }
}

