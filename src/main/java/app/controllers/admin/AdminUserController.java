package app.controllers.admin;

import app.dto.UserResponseDto;
import app.enums.UserRole;
import app.services.AdminService;
import app.utils.AlertUtil;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class AdminUsersController {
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

}