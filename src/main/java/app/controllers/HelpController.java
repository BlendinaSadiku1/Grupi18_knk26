package app.controllers;

import app.services.LanguageService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class HelpController {
    @FXML private Label titleLabel;
    @FXML private TextArea helpText;

    @FXML
    private void initialize() {
        titleLabel.setText(LanguageService.text("help"));
        helpText.setText(LanguageService.text("help.text"));
    }
}
