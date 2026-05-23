package app.controllers;

import app.services.AuthService;
import app.utils.AlertUtil;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ForgotPasswordController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private PasswordField confirmPasswordField;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleResetPassword() {

        String email = emailField.getText();
        String newPassword = newPasswordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (email.isBlank() || newPassword.isBlank() || confirmPassword.isBlank()) {

            AlertUtil.error(
                    "Validation Error",
                    "All fields are required."
            );

            return;
        }

        if (!newPassword.equals(confirmPassword)) {

            AlertUtil.error(
                    "Validation Error",
                    "Passwords do not match."
            );

            return;
        }

        boolean success = authService.resetPassword(email, newPassword);

        if (success) {

            AlertUtil.info(
                    "Success",
                    "Password reset successfully."
            );

            goToLogin();

        } else {

            AlertUtil.error(
                    "Reset Failed",
                    "User with this email was not found."
            );
        }
    }

    @FXML
    private void goToLogin() {
        try {
            Stage stage = (Stage) emailField.getScene().getWindow();

            Parent root = FXMLLoader.load(getClass().getResource("/views/login.fxml"));

            stage.setTitle("Login");
            stage.setScene(new Scene(root, 1100, 720));
            stage.centerOnScreen();

        } catch (Exception e) {
            AlertUtil.error("Navigation Error", e);
        }
    }
}
