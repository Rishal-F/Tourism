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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import model.Place;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminController {
    @FXML private TextField newNameField;
    @FXML private TextField newLocationField;
    @FXML private TextArea newDescField;
    @FXML private TextField newCategoryField;
    @FXML private TableView<Place> placesTable;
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
        loadPlaces();
    }

    public void setUser(int userId, String name) {
        this.currentUserId = userId;
        this.currentUserName = name;
    }

    private void loadPlaces() {
        ObservableList<Place> list = FXCollections.observableArrayList();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM places";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Place p = new Place(rs.getInt("place_id"), rs.getString("name"), rs.getString("location"), rs.getString("description"), rs.getString("category"));
                list.add(p);
            }
            placesTable.setItems(list);
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    @FXML
    public void handleAddPlace() {
        String name = newNameField.getText();
        String location = newLocationField.getText();
        String description = newDescField.getText();
        String category = newCategoryField.getText();
        if (name.isEmpty() || location.isEmpty() || category.isEmpty()) {
            messageLabel.setText("Fill required fields.");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO places (name, location, description, category) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, location);
            ps.setString(3, description);
            ps.setString(4, category);
            ps.executeUpdate();
            messageLabel.setText("Place added!");
            newNameField.clear();
            newLocationField.clear();
            newDescField.clear();
            newCategoryField.clear();
            loadPlaces();
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }

    @FXML
    public void handleDeletePlace() {
        Place sel = placesTable.getSelectionModel().getSelectedItem();
        if (sel == null) {
            messageLabel.setText("Select a place to delete.");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "DELETE FROM places WHERE place_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, sel.getPlaceId());
            ps.executeUpdate();
            messageLabel.setText("Place deleted!");
            loadPlaces();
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
            dc.setUser(currentUserId, currentUserName);
            Stage stage = (Stage) newNameField.getScene().getWindow();
            stage.setScene(new Scene(root, 800, 600));
        } catch (Exception ex) {
            messageLabel.setText("Error: " + ex.getMessage());
        }
    }
}
