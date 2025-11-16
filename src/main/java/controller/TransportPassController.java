package controller;

import database.DBConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

public class TransportPassController {
    @FXML private ComboBox<String> typeCombo;
    @FXML private TextField validityField;
    @FXML private Label messageLabel;
    private int userId;
    private String userName;

    public void setUser(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
    }

    @FXML
    public void handleApply() {
        String type = typeCombo.getValue();
        String validityStr = validityField.getText();
        if (type == null || validityStr.isEmpty()) {
            messageLabel.setText("Select type and enter validity date.");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            LocalDate validity = LocalDate.parse(validityStr);
            String sql = "INSERT INTO transport_pass (user_id, type, validity) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);
            ps.setString(2, type);
            ps.setDate(3, java.sql.Date.valueOf(validity));
            ps.executeUpdate();
            messageLabel.setText("Transport pass applied!");
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    @FXML
    public void backToDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard.fxml"));
            Parent root = loader.load();
            DashboardController dc = loader.getController();
            dc.setUser(userId, userName);
            Stage stage = (Stage) typeCombo.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }
}
