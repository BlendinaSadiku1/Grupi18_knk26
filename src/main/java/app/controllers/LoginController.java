package app.controllers;

import app.dto.LoginRequestDto;
import app.dto.LoginResponseDto;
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

public class LoginController {
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {
        try {
            LoginResponseDto user = authService.login(new LoginRequestDto(emailField.getText(), passwordField.getText()));
            SessionManager.login(user);
            open("/views/main.fxml", "Football Results System");
        } catch (Exception e) {
            AlertUtil.error("Login failed", e.getMessage());
        }
    }

    @FXML
    private void openRegister() {
        open("/views/register.fxml", "Register");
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
    @FXML
    private void goToForgotPassword() {
        try {
            Stage stage = (Stage) emailField.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/forgot-password.fxml"));
            stage.setScene(new Scene(loader.load()));
        } catch (Exception e) {
            AlertUtil.error("Could not open forgot password page.", e.getMessage());
        }
    }
}
