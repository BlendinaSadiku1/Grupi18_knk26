package app.controllers;

import app.dto.LoginResponseDto;
import app.dto.UserRequestDto;
import app.enums.UserRole;
import app.services.AuthService;
import app.utils.AlertUtil;
import app.utils.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleRegister() {
        try {
            String fullName = fullNameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            if (fullName.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
                AlertUtil.error("Validation error", "All fields are required.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                AlertUtil.error("Validation error", "Passwords do not match.");
                return;
            }

            LoginResponseDto user = authService.register(
                    new UserRequestDto(fullName, email, password, UserRole.USER)
            );

            SessionManager.login(user);
            open("/views/main.fxml", "Football Results System");

        } catch (Exception e) {
            AlertUtil.error("Register failed", e.getMessage());
        }
    }

    @FXML
    private void openLogin() {
        open("/views/login.fxml", "Login");
    }

    private void open(String resource, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(resource));
            Stage stage = (Stage) emailField.getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(new Scene(root, 1100, 720));
        } catch (Exception e) {
            AlertUtil.error("Navigation error", e.getMessage());
        }
    }
}