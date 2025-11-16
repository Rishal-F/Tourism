package controller;

import database.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Place;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardController {
    @FXML private TableView<Place> placesTable;
    @FXML private TextField searchField;
    @FXML private Label messageLabel;
    private int currentUserId;
    private String currentUserName;

    @FXML
    public void initialize() {
        if (placesTable.getColumns().size() >= 4) {
            TableColumn col0 = placesTable.getColumns().get(0);
            TableColumn col1 = placesTable.getColumns().get(1);
            TableColumn col2 = placesTable.getColumns().get(2);
            TableColumn col3 = placesTable.getColumns().get(3);
            col0.setCellValueFactory(new PropertyValueFactory("placeId"));
            col1.setCellValueFactory(new PropertyValueFactory("name"));
            col2.setCellValueFactory(new PropertyValueFactory("location"));
            col3.setCellValueFactory(new PropertyValueFactory("category"));
        }
        loadPlaces(null);
    }

    public void setUser(int userId, String name) {
        this.currentUserId = userId;
        this.currentUserName = name;
    }

    private void loadPlaces(String query) {
        ObservableList<Place> list = FXCollections.observableArrayList();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM places";
            if (query != null && !query.isEmpty()) {
                sql += " WHERE name LIKE ? OR category LIKE ?";
            }
            PreparedStatement ps = conn.prepareStatement(sql);
            if (query != null && !query.isEmpty()) {
                String q = "%" + query + "%";
                ps.setString(1, q);
                ps.setString(2, q);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Place p = new Place(rs.getInt("place_id"), rs.getString("name"), rs.getString("location"), rs.getString("description"), rs.getString("category"));
                list.add(p);
            }
            placesTable.setItems(list);
        } catch (Exception ex) {
            messageLabel.setText("Error loading places: " + ex.getMessage());
        }
    }

    @FXML
    public void handleSearch() {
        loadPlaces(searchField.getText());
    }

    @FXML
    public void handleLogout() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/login.fxml"));
            Stage stage = (Stage) placesTable.getScene().getWindow();
            stage.setScene(new Scene(root, 500, 400));
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    @FXML
    public void openBooking() {
        Place sel = placesTable.getSelectionModel().getSelectedItem();
        if (sel == null) {
            messageLabel.setText("Select a place first.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/booking.fxml"));
            Parent root = loader.load();
            BookingController bc = loader.getController();
            bc.setUser(currentUserId, currentUserName);
            bc.setPlaceId(sel.getPlaceId());
            Stage stage = (Stage) placesTable.getScene().getWindow();
            stage.setScene(new Scene(root, 500, 400));
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    @FXML
    public void openTransportPass() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/transport.fxml"));
            Parent root = loader.load();
            TransportPassController tc = loader.getController();
            tc.setUser(currentUserId, currentUserName);
            Stage stage = (Stage) placesTable.getScene().getWindow();
            stage.setScene(new Scene(root, 500, 400));
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    @FXML
    public void openAdmin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/admin.fxml"));
            Parent root = loader.load();
            AdminController ac = loader.getController();
            ac.setUser(currentUserId, currentUserName);
            Stage stage = (Stage) placesTable.getScene().getWindow();
            stage.setScene(new Scene(root, 900, 700));
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }
}
