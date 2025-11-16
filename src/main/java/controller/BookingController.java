package controller;

import database.DBConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class BookingController {
    @FXML private TextField bookingIdField; // Search booking id
    @FXML private TextField updateBookingIdField; // Optional: type booking id directly for update
    @FXML private TextField deleteBookingIdField; // Optional: type booking id directly for delete
    @FXML private TextField updatePlaceIdField; // Optional: type place id directly for update
    @FXML private TextField updateDateField; // Optional: type date directly for update
    @FXML private TextField placeIdField;
    @FXML private TextField dateField;
    @FXML private Label messageLabel;
    private int userId;
    private String userName;

    public void setUser(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    public void setPlaceId(int placeId) {
        placeIdField.setText(String.valueOf(placeId));
    }

    public void setBookingId(int bookingId) {
        bookingIdField.setText(String.valueOf(bookingId));
    }

    // CREATE: Insert new booking
    @FXML
    public void handleConfirm() {
        try (Connection conn = DBConnection.getConnection()) {
            int placeId = Integer.parseInt(placeIdField.getText());
            LocalDate date = LocalDate.parse(dateField.getText());
            String sql = "INSERT INTO bookings (user_id, place_id, date, status) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setInt(2, placeId);
            ps.setDate(3, java.sql.Date.valueOf(date));
            ps.setString(4, "CONFIRMED");
            ps.executeUpdate();
            messageLabel.setText("✓ Booking confirmed!");
            clearFields();
        } catch (NumberFormatException ex) {
            messageLabel.setText("Error: Invalid place ID format");
        } catch (java.time.format.DateTimeParseException ex) {
            messageLabel.setText("Error: Use date format YYYY-MM-DD");
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    // READ: Get booking details by ID
    @FXML
    public void handleGetBooking() {
        try (Connection conn = DBConnection.getConnection()) {
            if (bookingIdField.getText().isEmpty()) {
                messageLabel.setText("Error: Enter Booking ID to retrieve");
                return;
            }
            int bookingId = Integer.parseInt(bookingIdField.getText());
            String sql = "SELECT place_id, date, status FROM bookings WHERE booking_id = ? AND user_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, bookingId);
            ps.setInt(2, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                placeIdField.setText(String.valueOf(rs.getInt("place_id")));
                dateField.setText(rs.getDate("date").toString());
                // populate update/delete id fields to make editing easier
                if (updateBookingIdField != null) updateBookingIdField.setText(String.valueOf(bookingId));
                if (deleteBookingIdField != null) deleteBookingIdField.setText(String.valueOf(bookingId));
                    // populate update-specific place/date fields (shown in Update pane)
                    if (updatePlaceIdField != null) updatePlaceIdField.setText(String.valueOf(rs.getInt("place_id")));
                    if (updateDateField != null) updateDateField.setText(rs.getDate("date").toString());
                messageLabel.setText("✓ Booking found: " + rs.getString("status"));
            } else {
                messageLabel.setText("Error: Booking not found or unauthorized");
            }
        } catch (NumberFormatException ex) {
            messageLabel.setText("Error: Invalid Booking ID format");
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    // UPDATE: Modify existing booking
    @FXML
    public void handleUpdateBooking() {
        try (Connection conn = DBConnection.getConnection()) {
            // Allow typing booking id directly into updateBookingIdField OR use bookingIdField from search
            String bookingIdText = (updateBookingIdField != null && !updateBookingIdField.getText().isEmpty()) ? updateBookingIdField.getText() : bookingIdField.getText();
            if (bookingIdText == null || bookingIdText.isEmpty()) {
                messageLabel.setText("Error: Enter Booking ID to update");
                return;
            }
            int bookingId = Integer.parseInt(bookingIdText);
                // Read new values from the Update pane if available, otherwise fallback to the generic create fields
                String placeText = (updatePlaceIdField != null && !updatePlaceIdField.getText().trim().isEmpty()) ? updatePlaceIdField.getText().trim() : placeIdField.getText().trim();
                String dateText = (updateDateField != null && !updateDateField.getText().trim().isEmpty()) ? updateDateField.getText().trim() : dateField.getText().trim();
                int placeId = Integer.parseInt(placeText);
                LocalDate date = LocalDate.parse(dateText);
            
            String sql = "UPDATE bookings SET place_id = ?, date = ? WHERE booking_id = ? AND user_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, placeId);
            ps.setDate(2, java.sql.Date.valueOf(date));
            ps.setInt(3, bookingId);
            ps.setInt(4, userId);
            int rowsAffected = ps.executeUpdate();
            
            if (rowsAffected > 0) {
                messageLabel.setText("✓ Booking updated successfully!");
                clearFields();
            } else {
                messageLabel.setText("Error: Booking not found or unauthorized");
            }
        } catch (NumberFormatException ex) {
            messageLabel.setText("Error: Invalid ID or format");
        } catch (java.time.format.DateTimeParseException ex) {
            messageLabel.setText("Error: Use date format YYYY-MM-DD");
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    // DELETE: Remove booking
    @FXML
    public void handleDeleteBooking() {
        try (Connection conn = DBConnection.getConnection()) {
            // Allow typing booking id directly into deleteBookingIdField OR use bookingIdField from search
            String bookingIdText = (deleteBookingIdField != null && !deleteBookingIdField.getText().isEmpty()) ? deleteBookingIdField.getText() : bookingIdField.getText();
            if (bookingIdText == null || bookingIdText.isEmpty()) {
                messageLabel.setText("Error: Enter Booking ID to delete");
                return;
            }
            int bookingId = Integer.parseInt(bookingIdText);
            
            String sql = "DELETE FROM bookings WHERE booking_id = ? AND user_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, bookingId);
            ps.setInt(2, userId);
            int rowsAffected = ps.executeUpdate();
            
            if (rowsAffected > 0) {
                messageLabel.setText("✓ Booking deleted successfully!");
                clearFields();
            } else {
                messageLabel.setText("Error: Booking not found or unauthorized");
            }
        } catch (NumberFormatException ex) {
            messageLabel.setText("Error: Invalid Booking ID format");
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    private void clearFields() {
        if (bookingIdField != null) bookingIdField.clear();
        if (updateBookingIdField != null) updateBookingIdField.clear();
        if (deleteBookingIdField != null) deleteBookingIdField.clear();
            if (updatePlaceIdField != null) updatePlaceIdField.clear();
            if (updateDateField != null) updateDateField.clear();
        placeIdField.clear();
        dateField.clear();
    }

    @FXML
    public void backToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
            Parent root = loader.load();
            DashboardController dc = loader.getController();
            dc.setUser(userId, userName);
            Stage stage = (Stage) placeIdField.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }
}
