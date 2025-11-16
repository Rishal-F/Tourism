package model;

import java.time.LocalDate;

public class Booking {
    private int bookingId;
    private int userId;
    private int placeId;
    private LocalDate date;
    private String status;

    public Booking() {}

    public Booking(int bookingId, int userId, int placeId, LocalDate date, String status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.placeId = placeId;
        this.date = date;
        this.status = status;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public int getPlaceId() { return placeId; }
    public void setPlaceId(int placeId) { this.placeId = placeId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
