package app.controllers.admin;

import app.dto.UserResponseDto;
import app.enums.UserRole;
import app.services.AdminService;
import app.utils.AlertUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdminUserController {
    @FXML
    private TableView<UserResponseDto> table;
    @FXML
    private TableColumn<UserResponseDto, Integer> idColumn;
    @FXML
    private TableColumn<UserResponseDto, String> nameColumn;
    @FXML
    private TableColumn<UserResponseDto, String> emailColumn;
    @FXML
    private TableColumn<UserResponseDto, UserRole> roleColumn;
    @FXML
    private ComboBox<UserRole> roleCombo;

    private final AdminService adminService = new AdminService();

    @FXML private void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        roleCombo.setItems(FXCollections.observableArrayList(UserRole.values()));
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) roleCombo.setValue(selected.getRole());
        });
        loadData();
    }

    @FXML private void updateRole() {
        UserResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null || roleCombo.getValue() == null) { AlertUtil.warning("Selection", "Select user and role."); return; }
        try { adminService.updateUserRole(selected.getId(), roleCombo.getValue()); loadData(); }
        catch (Exception e) { AlertUtil.error("Admin error", e.getMessage()); }
    }

    @FXML private void deleteUser() {
        UserResponseDto selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) { AlertUtil.warning("Selection", "Select a user first."); return; }
        try { adminService.deleteUser(selected.getId()); loadData(); }
        catch (Exception e) { AlertUtil.error("Admin error", e.getMessage()); }
    }

    private void loadData() { table.setItems(FXCollections.observableArrayList(adminService.getUsers())); }
}